import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, interval, map, shareReplay, catchError, of } from 'rxjs';

// Consolidate interfaces in sensor.service.ts

export interface TelemetryPoint {
  timestamp: string;
  vibration: number;
  temperature: number;
}

export interface Equipment {
  equipmentId: number;
  name: string;
  type: string;
  manufacturer: string;
  currentStatus: 'Operational' | 'Maintenance' | 'Down';
  healthScore?: number;
  location: string;
  sensors?: any[];
}

@Injectable({
  providedIn: 'root'
})
export class EquipmentService {
  private http = inject(HttpClient);
  private apiUrl = '/api/equipment';
  private importUrl = '/api/import/equipment';

  // REAL-TIME TELEMETRY STREAM (Simulated for UI)
  private telemetryStream$ = interval(2000).pipe(
    map(() => ({
      timestamp: new Date().toISOString(),
      vibration: Number((Math.random() * 2 + 0.1).toFixed(2)),
      temperature: Number((Math.random() * 10 + 40).toFixed(1))
    })),
    shareReplay(1)
  );

  getEquipment(): Observable<Equipment[]> {
    return this.http.get<Equipment[]>(this.apiUrl).pipe(
      catchError(() => of([]))
    );
  }

  importEquipment(file: File): Observable<any> {
    const formData = new FormData();
    formData.append('file', file);
    return this.http.post(this.importUrl, formData, { responseType: 'text' });
  }

  getLiveTelemetry(): Observable<TelemetryPoint> {
    return this.telemetryStream$;
  }

  getDashboardStats(): Observable<any> {
    return this.getEquipment().pipe(
      map(assets => ({
        total: assets.length,
        alerts: assets.filter(a => (a.healthScore || 100) < 70).length,
        avgHealth: assets.length > 0 
          ? Math.round(assets.reduce((acc, curr) => acc + (curr.healthScore || 100), 0) / assets.length)
          : 0
      }))
    );
  }
}
