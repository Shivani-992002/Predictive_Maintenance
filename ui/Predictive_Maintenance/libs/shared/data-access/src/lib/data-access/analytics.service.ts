import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface AnalyticsData {
  availability: number;
  mtbf: number;
  mttr: number;
  totalCostSavings: number;
  costBreakdown: Record<string, number>;
}

@Injectable({
  providedIn: 'root',
})
export class AnalyticsService {
  private http = inject(HttpClient);
  private apiUrl = '/api/analytics'; // Adjust base URL as needed

  getGlobalAnalytics(): Observable<AnalyticsData> {
    return this.http.get<AnalyticsData>(`${this.apiUrl}/global`);
  }

  getEquipmentAnalytics(id: number): Observable<AnalyticsData> {
    return this.http.get<AnalyticsData>(`${this.apiUrl}/equipment/${id}`);
  }

  getHistory(): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}/history`);
  }

  exportExcel(): Observable<Blob> {
    return this.http.get(`${this.apiUrl}/export/excel`, { responseType: 'blob' });
  }
}
