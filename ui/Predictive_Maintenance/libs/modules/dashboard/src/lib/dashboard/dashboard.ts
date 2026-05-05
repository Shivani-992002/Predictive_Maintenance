import { Component, inject, OnInit, OnDestroy, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { EquipmentService, AnalyticsService, AnalyticsData, PersonaService, Persona, AuthService, AlertService } from '@pm-monorepo/data-access';
import { HighchartsChartComponent } from 'highcharts-angular';
import { AlertSidebar } from '@pm-monorepo/alerts';
import * as Highcharts from 'highcharts';
import { Subscription, forkJoin, map } from 'rxjs';
import { CUSTOM_ELEMENTS_SCHEMA } from '@angular/core';

@Component({
  selector: 'lib-dashboard',
  standalone: true,
  imports: [CommonModule, HighchartsChartComponent, AlertSidebar],
  schemas: [CUSTOM_ELEMENTS_SCHEMA],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.css',
})
export class Dashboard implements OnInit, OnDestroy {
  private baseEquipmentService = inject(EquipmentService);
  private analyticsService = inject(AnalyticsService);
  private authService = inject(AuthService);
  public personaService = inject(PersonaService);
  public alertService = inject(AlertService);

  stats$ = this.baseEquipmentService.getDashboardStats();
  analyticsData = signal<AnalyticsData | null>(null);
  history$ = this.analyticsService.getHistory();
  activeAlertsCount$ = this.alertService.activeAlerts$.pipe(map(a => a.length));
  
  sidebarOpen = false;
  private subscription?: Subscription;

  // Chart 1: Maintenance Team (Live Sensor Heartbeat)
  liveChartOptions: Highcharts.Options = {
    chart: { type: 'area', backgroundColor: 'transparent', height: 180 },
    title: { text: '' },
    xAxis: { visible: false },
    yAxis: { visible: false },
    credits: { enabled: false },
    legend: { enabled: false },
    series: [{
      name: 'Vibration',
      data: [65, 70, 68, 72, 75, 71, 69, 74, 80],
      color: '#10b981',
      type: 'area'
    }]
  };

  // Chart 2: Production Manager (Availability Over Time)
  availabilityChartOptions: Highcharts.Options = {
    chart: { type: 'column', backgroundColor: 'transparent', height: 260 },
    title: { text: '' },
    xAxis: { categories: ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun'] },
    yAxis: { title: { text: 'Uptime %' }, max: 100 },
    credits: { enabled: false },
    legend: { enabled: false },
    series: [{
      name: 'Availability',
      data: [98.5, 99.1, 97.8, 98.4, 99.5, 96.2, 98.9],
      color: '#3b82f6',
      type: 'column'
    }]
  };

  // Chart 3: Executive (ROI / Cost Savings)
  roiChartOptions: Highcharts.Options = {
    chart: { type: 'pie', backgroundColor: 'transparent', height: 260 },
    title: { text: '' },
    credits: { enabled: false },
    plotOptions: {
      pie: { 
        innerSize: '60%',
        dataLabels: { enabled: true, format: '{point.name}: {point.percentage:.1f}%' }
      }
    },
    series: [{
      name: 'Savings',
      data: [
        { name: 'Avoided Downtime', y: 15400, color: '#10b981' },
        { name: 'Maintenance Optimization', y: 8200, color: '#3b82f6' },
        { name: 'Parts Inventory', y: 4100, color: '#f59e0b' }
      ],
      type: 'pie'
    }]
  };

  updateFlag = false;
  hc = Highcharts;

  exportReport() {
    this.analyticsService.exportExcel().subscribe(blob => {
      const url = window.URL.createObjectURL(blob);
      const a = document.createElement('a');
      a.href = url;
      a.download = 'predictive_maintenance_report.xlsx';
      a.click();
      window.URL.revokeObjectURL(url);
    });
  }

  setPersona(persona: Persona) {
    this.personaService.setPersona(persona);
  }

  toggleSidebar() {
    this.sidebarOpen = !this.sidebarOpen;
  }

  ngOnInit() {
    // 1. Fail-safe: if no token, force login
    if (!this.authService.getToken()) {
      import('@angular/router').then(m => inject(m.Router).navigate(['/login']));
      return;
    }

    // 2. Restore persona from user roles if not already set (e.g. on direct refresh)
    const user = this.authService.getUser();
    if (user && user.roles && this.personaService.currentPersona === 'maintenance') {
      this.personaService.setPersonaFromRoles(user.roles);
    }


    // Refresh history
    this.history$ = this.analyticsService.getHistory();
    
    // 1. Subscribe to analytics data for Production/Executive views
    this.analyticsService.getGlobalAnalytics().subscribe((data: AnalyticsData) => {
      this.analyticsData.set(data);
    });

    // 2. Continuous telemetry simulation for Maintenance view
    this.subscription = this.baseEquipmentService.getLiveTelemetry().subscribe(point => {
      if (this.liveChartOptions.series) {
        const series = this.liveChartOptions.series[0] as Highcharts.SeriesAreaOptions;
        if (series.data) {
          (series.data as number[]).push(point.vibration * 40 + 20); 
          if (series.data.length > 15) series.data.shift();
          this.updateFlag = true;
        }
      }
    });
  }

  ngOnDestroy() {
    this.subscription?.unsubscribe();
  }
}
