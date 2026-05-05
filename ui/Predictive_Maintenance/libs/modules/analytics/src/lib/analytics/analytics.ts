import { Component, inject, OnInit, OnDestroy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HighchartsChartComponent, provideHighcharts } from 'highcharts-angular';
import * as Highcharts from 'highcharts';
import { EquipmentService } from '@pm-monorepo/data-access';
import { Subscription } from 'rxjs';

@Component({
  selector: 'lib-analytics',
  standalone: true,
  imports: [CommonModule, HighchartsChartComponent],
  templateUrl: './analytics.html',
  styleUrl: './analytics.css',
})
export class Analytics implements OnInit, OnDestroy {
  private equipmentService = inject(EquipmentService);
  private subscription?: Subscription;

  chartOptions: Highcharts.Options = {
    chart: {
      type: 'spline',
      backgroundColor: 'transparent',
      style: { fontFamily: 'Outfit, sans-serif' }
    },
    title: { text: 'Real-time Telemetry Trend', style: { color: '#f1f5f9' } },
    xAxis: { type: 'datetime', labels: { style: { color: '#94a3b8' } } },
    yAxis: {
      title: { text: 'Measured Values', style: { color: '#94a3b8' } },
      labels: { style: { color: '#94a3b8' } },
      gridLineColor: 'rgba(255, 255, 255, 0.05)'
    },
    series: [
      { name: 'Vibration (mm/s)', data: [], color: '#38bdf8', type: 'spline' },
      { name: 'Temperature (°C)', data: [], color: '#f59e0b', type: 'spline' }
    ],
    legend: { itemStyle: { color: '#94a3b8' } },
    credits: { enabled: false }
  };

  updateFlag = false;

  ngOnInit() {
    this.subscription = this.equipmentService.getLiveTelemetry().subscribe(point => {
      const x = new Date(point.timestamp).getTime();
      
      if (this.chartOptions.series) {
        // Update Vibration
        const vibSeries = this.chartOptions.series[0] as Highcharts.SeriesSplineOptions;
        if (vibSeries.data) {
           (vibSeries.data as any).push([x, point.vibration]);
           if (vibSeries.data.length > 20) vibSeries.data.shift();
        }
        
        // Update Temperature
        const tempSeries = this.chartOptions.series[1] as Highcharts.SeriesSplineOptions;
        if (tempSeries.data) {
           (tempSeries.data as any).push([x, point.temperature]);
           if (tempSeries.data.length > 20) tempSeries.data.shift();
        }
      }
      
      this.updateFlag = true;
    });
  }

  ngOnDestroy() {
    this.subscription?.unsubscribe();
  }
}
