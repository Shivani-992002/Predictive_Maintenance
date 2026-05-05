import { Component, inject, Input, Output, EventEmitter } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AlertService, Alert } from '@pm-monorepo/data-access';
import { Observable } from 'rxjs';

@Component({
  selector: 'lib-alert-sidebar',
  standalone: true,
  imports: [CommonModule],
  template: `
    <div class="alert-sidebar" [class.open]="isOpen">
      <div class="sidebar-header">
        <h3>Alert Management</h3>
        <button class="close-btn" (click)="close.emit()">×</button>
      </div>
      
      <div class="alert-list">
        <div *ngIf="(alerts$ | async)?.length === 0" class="empty-state">
          No active alerts. All systems nominal.
        </div>
        
        <div *ngFor="let alert of alerts$ | async" class="alert-card" [ngClass]="alert.severity.toLowerCase()">
          <div class="card-header">
            <span class="severity-badge">{{ alert.severity }}</span>
            <span class="time">{{ alert.timestamp | date:'shortTime' }}</span>
          </div>
          <div class="card-body">
            <strong>{{ alert.equipmentName }}</strong>
            <p>{{ alert.message }}</p>
          </div>
          <div class="card-actions">
            <button class="btn-sm" *ngIf="alert.status === 'Active'" (click)="acknowledge(alert.id)">Acknowledge</button>
            <button class="btn-sm primary" (click)="resolve(alert.id)">Resolve & Dismiss</button>
          </div>
        </div>
      </div>
    </div>
  `,
  styles: [`
    .alert-sidebar {
      position: fixed;
      top: 0;
      right: -400px;
      width: 380px;
      height: 100vh;
      background: rgba(15, 23, 42, 0.95);
      backdrop-filter: blur(10px);
      border-left: 1px solid rgba(255, 255, 255, 0.1);
      z-index: 1000;
      transition: right 0.3s cubic-bezier(0.4, 0, 0.2, 1);
      display: flex;
      flex-direction: column;
      box-shadow: -10px 0 30px rgba(0, 0, 0, 0.5);
    }
    .alert-sidebar.open {
      right: 0;
    }
    .sidebar-header {
      padding: 20px;
      display: flex;
      justify-content: space-between;
      align-items: center;
      border-bottom: 1px solid rgba(255, 255, 255, 0.1);
    }
    .sidebar-header h3 { margin: 0; color: #fff; font-size: 1.2rem; }
    .close-btn { background: none; border: none; color: #94a3b8; font-size: 2rem; cursor: pointer; }
    
    .alert-list {
      flex: 1;
      overflow-y: auto;
      padding: 20px;
    }
    .alert-card {
      background: rgba(255, 255, 255, 0.05);
      border-radius: 12px;
      padding: 15px;
      margin-bottom: 15px;
      border-left: 4px solid #64748b;
    }
    .alert-card.critical { border-left-color: #ef4444; background: rgba(239, 68, 68, 0.1); }
    .alert-card.warning { border-left-color: #f59e0b; background: rgba(245, 158, 11, 0.1); }
    
    .card-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 8px; }
    .severity-badge { font-size: 0.75rem; font-weight: bold; text-transform: uppercase; }
    .time { font-size: 0.75rem; color: #94a3b8; }
    
    .card-body strong { color: #f8fafc; display: block; margin-bottom: 4px; }
    .card-body p { margin: 0; font-size: 0.9rem; color: #cbd5e1; line-height: 1.4; }
    
    .card-actions { display: flex; gap: 8px; margin-top: 12px; }
    .btn-sm { 
      padding: 6px 12px; font-size: 0.8rem; border-radius: 6px; cursor: pointer;
      background: rgba(255, 255, 255, 0.1); color: #fff; border: none;
    }
    .btn-sm.primary { background: #3b82f6; }
    .empty-state { text-align: center; color: #94a3b8; margin-top: 40px; }
  `]
})
export class AlertSidebar {
  @Input() isOpen = false;
  @Output() close = new EventEmitter<void>();

  private alertService = inject(AlertService);
  alerts$: Observable<Alert[]> = this.alertService.activeAlerts$;

  acknowledge(id: number) {
    this.alertService.acknowledgeAlert(id).subscribe();
  }

  resolve(id: number) {
    this.alertService.completeRepair(id).subscribe();
  }
}
