import { isPlatformBrowser } from '@angular/common';
import { Component, AfterViewInit, OnDestroy, ElementRef, ViewChild, PLATFORM_ID, inject } from '@angular/core';
import Chart from 'chart.js/auto';

@Component({
  selector: 'app-pie',
  standalone: true,
  templateUrl: './pie.html',
  styleUrls: ['./pie.css']
})
export class Pie implements AfterViewInit, OnDestroy {
  private readonly platformId = inject(PLATFORM_ID);

  @ViewChild('pieCanvas', { static: false }) pieCanvas!: ElementRef<HTMLCanvasElement>;

  private chart?: Chart;

  ngAfterViewInit(): void {
    if (!isPlatformBrowser(this.platformId)) {
      return;
    }

    this.chart = new Chart(this.pieCanvas.nativeElement, {
      type: 'pie',
      data: {
        labels: ['Excellent', 'Very Good', 'Good', 'Satisfactory', 'Unsatisfactory'],
        datasets: [{
          data: [17, 33, 30, 18, 2],
          backgroundColor: [
            '#2563eb',
            '#4ade80',
            '#a3a3a3',
            '#f59e0b',
            '#dc2626'
          ]
        }]
      },
      options: {
        responsive: true
      }
    });
  }

  ngOnDestroy(): void {
    if (!isPlatformBrowser(this.platformId)) {
      return;
    }
    this.chart?.destroy();
  }
}