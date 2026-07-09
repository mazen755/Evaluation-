import { isPlatformBrowser } from '@angular/common';
import { Component, AfterViewInit, OnDestroy, PLATFORM_ID, inject } from '@angular/core';
import Chart from 'chart.js/auto';

@Component({
  selector: 'app-chart',
  templateUrl: './chart.html',
  styleUrls: ['./chart.css']
})
export class ChartComponent implements AfterViewInit, OnDestroy {
  private readonly platformId = inject(PLATFORM_ID);
  private barChart?: Chart;
  private lineChart?: Chart;

  ngAfterViewInit(): void {
    if (!isPlatformBrowser(this.platformId)) {
      return;
    }

    this.barChart = new Chart('barChart', {
      type: 'bar',
      data: {
        labels: ['Grade 10', 'Grade 11', 'Grade 12'],
        datasets: [{
          label: 'Students',
          data: [47, 29, 38],
          backgroundColor: '#4F46E5'
        }]
      },
      options: {
        responsive: true,
        maintainAspectRatio: false
      }
    });

    this.lineChart = new Chart('lineChart', {
      type: 'line',
      data: {
        labels: ['Grade 10', 'Grade 11', 'Grade 12'],
        datasets: [{
          label: 'Average Grades',
          data: [81, 85, 80],
          borderColor: '#4F46E5',
          backgroundColor: 'rgba(79,70,229,0.2)',
          fill: true,
          tension: 0.4
        }]
      },
      options: {
        responsive: true,
        maintainAspectRatio: false
      }
    });
  }

  ngOnDestroy(): void {
    if (!isPlatformBrowser(this.platformId)) {
      return;
    }
    this.barChart?.destroy();
    this.lineChart?.destroy();
  }
}

export { Chart };
