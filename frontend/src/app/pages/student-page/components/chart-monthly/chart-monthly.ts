import {
  Component,
  Input,
  OnChanges,
  SimpleChanges,
  AfterViewInit,
  inject,
  PLATFORM_ID
} from '@angular/core';
import { isPlatformBrowser } from '@angular/common';
import { Chart } from 'chart.js/auto';

@Component({
  selector: 'app-chart-monthly',
  standalone: true,
  imports: [],
  templateUrl: './chart-monthly.html',
  styleUrl: './chart-monthly.css',
})
export class ChartsMonthly implements AfterViewInit, OnChanges {

  private readonly platformId = inject(PLATFORM_ID);

  @Input() monthlyScores: any[] = [];

  chart!: Chart;
  viewInitialized = false;

  ngAfterViewInit(): void {
    if (!isPlatformBrowser(this.platformId)) {
      return;
    }

    this.viewInitialized = true;
    this.loadChart();
  }

  ngOnChanges(changes: SimpleChanges): void {
    if (changes['monthlyScores'] && this.viewInitialized) {
      this.loadChart();
    }
  }

  loadChart() {

    if (!this.monthlyScores || this.monthlyScores.length === 0) {
      return;
    }

    const canvas = document.getElementById('scoreChart') as HTMLCanvasElement;

    if (!canvas) {
      return;
    }

    if (this.chart) {
      this.chart.destroy();
    }

    this.chart = new Chart(canvas, {
      type: 'line',
      data: {
        labels: this.monthlyScores.map(x => x.monthName),
        datasets: [
          {
            label: 'Average Score',
            data: this.monthlyScores.map(x => x.averageScore),
            borderColor: '#720000',
            backgroundColor: '#720000',
            pointBackgroundColor: '#720000',
            pointBorderColor: '#720000',
            borderWidth: 2,
            tension: 0.3
          }
        ]
      },
      options: {
        responsive: true
      }
    });
  }
}