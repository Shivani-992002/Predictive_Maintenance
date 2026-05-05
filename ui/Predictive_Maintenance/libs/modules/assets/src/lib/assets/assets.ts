import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { EquipmentService, Equipment, SensorService, Sensor } from '@pm-monorepo/data-access';
import { Observable } from 'rxjs';
import { ThresholdModal } from './threshold-modal.component';

@Component({
  selector: 'lib-assets',
  standalone: true,
  imports: [CommonModule, ThresholdModal],
  templateUrl: './assets.html',
  styleUrl: './assets.css',
})
export class Assets {
  public equipmentService = inject(EquipmentService);
  public sensorService = inject(SensorService);
  assets$: Observable<Equipment[]> = this.equipmentService.getEquipment();

  selectedSensor: Sensor | null = null;
  showModal = false;

  getStatusClass(status?: string): string {
    if (!status) return 'status-healthy';
    switch (status.toLowerCase()) {
      case 'operational': return 'status-healthy';
      case 'maintenance': return 'status-warning';
      case 'down': return 'status-critical';
      default: return 'status-healthy';
    }
  }

  configureAsset(asset: Equipment) {
    this.sensorService.getAllSensors().subscribe(sensors => {
      const firstSensor = sensors.find(s => s.equipmentId === asset.equipmentId);
      if (firstSensor) {
        this.selectedSensor = firstSensor;
        this.showModal = true;
      } else {
        alert('No sensors configured for this machine yet.');
      }
    });
  }

  refreshAssets() {
    this.assets$ = this.equipmentService.getEquipment();
  }

  onFileSelected(event: any) {
    const file: File = event.target.files[0];
    if (file) {
      this.equipmentService.importEquipment(file).subscribe({
        next: (resp) => {
          alert('Bulk Import Successful: ' + resp);
          this.assets$ = this.equipmentService.getEquipment();
        },
        error: (err) => {
          alert('Import Failed! Please check CSV format (Name, Type, Manufacturer, Location)');
          console.error(err);
        }
      });
    }
  }
}
