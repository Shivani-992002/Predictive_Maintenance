import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Sensor {
  sensorId: number;
  sensorType: string;
  unitOfMeasure: string;
  equipmentId: number;
  minThreshold?: number;
  maxThreshold?: number;
}

@Injectable({
  providedIn: 'root',
})
export class SensorService {
  private http = inject(HttpClient);
  private apiUrl = '/api/sensors';

  getAllSensors(): Observable<Sensor[]> {
    return this.http.get<Sensor[]>(this.apiUrl);
  }

  getSensorById(id: number): Observable<Sensor> {
    return this.http.get<Sensor>(`${this.apiUrl}/${id}`);
  }

  updateSensorThresholds(id: number, min: number, max: number): Observable<Sensor> {
    return this.http.put<Sensor>(`${this.apiUrl}/${id}`, { minThreshold: min, maxThreshold: max });
  }
}
