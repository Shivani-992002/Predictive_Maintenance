import { Component, Input, Output, EventEmitter, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { SensorService, Sensor } from '@pm-monorepo/data-access';

@Component({
  selector: 'lib-threshold-modal',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <div class="modal-overlay" (click)="close.emit()">
      <div class="modal-content" (click)="$event.stopPropagation()">
        <header class="modal-header">
          <h3>Configure Sensor Thresholds</h3>
          <button class="close-btn" (click)="close.emit()">×</button>
        </header>
        
        <div class="modal-body" *ngIf="sensor">
          <div class="sensor-info">
            <label>Sensor ID:</label> <span>#{{ sensor.sensorId }}</span>
            <label>Type:</label> <span>{{ sensor.sensorType }}</span>
          </div>

          <form (submit)="save()">
            <div class="form-group">
              <label>Minimum Threshold ({{ sensor.unitOfMeasure }})</label>
              <input type="number" [(ngModel)]="min" name="min" placeholder="e.g. 0">
            </div>
            <div class="form-group">
              <label>Maximum Threshold ({{ sensor.unitOfMeasure }})</label>
              <input type="number" [(ngModel)]="max" name="max" placeholder="e.g. 100">
            </div>
            
            <div class="modal-actions">
              <button type="button" class="btn-secondary" (click)="close.emit()">Cancel</button>
              <button type="submit" class="btn-primary">Save Changes</button>
            </div>
          </form>
        </div>
      </div>
    </div>
  `,
  styles: [`
    .modal-overlay {
      position: fixed;
      inset: 0;
      background: rgba(15, 23, 42, 0.8);
      backdrop-filter: blur(4px);
      z-index: 1000;
      display: flex;
      align-items: center;
      justify-content: center;
    }
    .modal-content {
      background: #1e293b;
      border: 1px solid rgba(255, 255, 255, 0.1);
      border-radius: 20px;
      width: 400px;
      overflow: hidden;
      box-shadow: 0 20px 50px rgba(0,0,0,0.3);
    }
    .modal-header {
      padding: 1.25rem;
      border-bottom: 1px solid rgba(255, 255, 255, 0.05);
      display: flex;
      justify-content: space-between;
      align-items: center;
    }
    .modal-header h3 { font-size: 1rem; color: #f1f5f9; }
    .close-btn { background: transparent; border: none; font-size: 1.5rem; color: #64748b; cursor: pointer; }
    
    .modal-body { padding: 1.5rem; }
    .sensor-info { margin-bottom: 1.5rem; font-size: 0.8125rem; color: #94a3b8; display: grid; grid-template-columns: 80px 1fr; gap: 0.5rem; }
    .sensor-info span { color: #f1f5f9; font-weight: 600; }

    .form-group { margin-bottom: 1.25rem; }
    .form-group label { display: block; font-size: 0.75rem; color: #64748b; margin-bottom: 0.5rem; text-transform: uppercase; }
    .form-group input { 
      width: 100%; border: 1px solid rgba(255, 255, 255, 0.05); background: #0f172a; 
      padding: 0.75rem; border-radius: 8px; color: #f1f5f9; 
    }
    
    .modal-actions { display: flex; gap: 0.75rem; margin-top: 2rem; }
    .btn-secondary { flex: 1; padding: 0.75rem; background: transparent; border: 1px solid rgba(255, 255, 255, 0.05); color: #94a3b8; border-radius: 10px; cursor: pointer; }
    .btn-primary { flex: 1; padding: 0.75rem; background: linear-gradient(135deg, #0ea5e9, #2563eb); border: none; color: white; border-radius: 10px; cursor: pointer; }
  `]
})
export class ThresholdModal {
  @Input() sensor!: Sensor;
  @Output() close = new EventEmitter<void>();
  @Output() updated = new EventEmitter<void>();

  private sensorService = inject(SensorService);
  min!: number;
  max!: number;

  ngOnChanges() {
    if (this.sensor) {
      this.min = this.sensor.minThreshold || 0;
      this.max = this.sensor.maxThreshold || 0;
    }
  }

  save() {
    this.sensorService.updateSensorThresholds(this.sensor.sensorId, this.min, this.max).subscribe(() => {
      this.updated.emit();
      this.close.emit();
    });
  }
}
