import { Component, Input, OnChanges, SimpleChanges } from '@angular/core';
import { Chart } from 'chart.js/auto';

@Component({
  selector: 'app-chart-overview',
  standalone: true,
  imports: [],
  templateUrl: './chart-overview.html',
  styleUrl: './chart-overview.css',
})
export class ChartsOverview implements OnChanges {

  @Input() attendanceOverview: any[] = [];
  @Input() gradeDistribution: any[] = [];

  attendanceChart: Chart | null = null;
  gradeChart: Chart | null = null;

  ngOnChanges(changes: SimpleChanges): void {

    if (this.attendanceOverview?.length) {
      this.loadAttendance();
    }

    if (this.gradeDistribution?.length) {
      this.loadGradeDistribution();
    }

  }

  loadAttendance() {

    if (this.attendanceChart) {
      this.attendanceChart.destroy();
    }

    const canvas = document.getElementById('attendanceChart') as HTMLCanvasElement;

    if (!canvas) return;

    this.attendanceChart = new Chart(canvas, {
      type: 'bar',
      data: {
        labels: this.attendanceOverview.map(x => x.period),
        datasets: [
          {
            label: 'Attendance %',
            data: this.attendanceOverview.map(x => x.attendancePercentage)
          }
        ]
      },
      options: {
        responsive: true,
        maintainAspectRatio: false
      }
    });

  }

  loadGradeDistribution() {

    if (this.gradeChart) {
      this.gradeChart.destroy();
    }

    const canvas = document.getElementById('gradeChart') as HTMLCanvasElement;

    if (!canvas) return;

    this.gradeChart = new Chart(canvas, {
      type: 'pie',
      data: {
        labels: this.gradeDistribution.map(x => x.grade),
        datasets: [
          {
            data: this.gradeDistribution.map(x => x.count)
          }
        ]
      },
      options: {
        responsive: true,
        maintainAspectRatio: false
      }
    });

  }

}