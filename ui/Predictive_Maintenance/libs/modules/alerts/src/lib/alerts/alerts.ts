import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AlertService, Alert } from '@pm-monorepo/data-access';
import { Observable } from 'rxjs';

@Component({
  selector: 'lib-alerts',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './alerts.html',
  styleUrl: './alerts.css',
})
export class Alerts implements OnInit {
  private alertService = inject(AlertService);
  alerts$: Observable<Alert[]> = this.alertService.getAlerts();

  ngOnInit() {}

  getSeverityClass(severity: string): string {
    return `severity-${severity.toLowerCase()}`;
  }

  acknowledge(id: number) {
    this.alertService.acknowledgeAlert(id).subscribe(() => {
      this.alerts$ = this.alertService.getAlerts();
    });
  }

  scheduleRepair(alertId: number) {
    // For demo/sim, we use a fixed technician name.
    this.alertService.scheduleRepair(alertId, 'Admin Tech').subscribe(() => {
      this.alerts$ = this.alertService.getAlerts();
    });
  }

  completeRepair(alertId: number) {
    this.alertService.completeRepair(alertId).subscribe(() => {
      this.alerts$ = this.alertService.getAlerts();
    });
  }
}
