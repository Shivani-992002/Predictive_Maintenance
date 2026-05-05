import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, BehaviorSubject, timer, switchMap, tap, catchError, of, Subscription } from 'rxjs';

export interface Alert {
  id: number;
  equipmentId: number;
  equipmentName: string;
  severity: 'Critical' | 'Warning' | 'Info';
  message: string;
  timestamp: string;
  status: 'Active' | 'Acknowledged' | 'Resolved' | 'Scheduled' | 'Completed';
  maintenanceRecordId?: number;
}

@Injectable({
  providedIn: 'root',
})
export class AlertService {
  private http = inject(HttpClient);
  private readonly API_URL = '/api/alerts';
  
  private activeAlertsSubject = new BehaviorSubject<Alert[]>([]);
  activeAlerts$ = this.activeAlertsSubject.asObservable();
  
  private pollingSubscription?: Subscription;

  constructor() {
    this.startPolling();
  }

  startPolling(intervalMs: number = 15000) {
    if (this.pollingSubscription) return;

    this.pollingSubscription = timer(0, intervalMs).pipe(
      switchMap(() => this.getActiveAlerts()),
      tap(alerts => this.activeAlertsSubject.next(alerts)),
      catchError(err => {
        console.error('Alert polling failed', err);
        return of([]);
      })
    ).subscribe();
  }

  stopPolling() {
    this.pollingSubscription?.unsubscribe();
    this.pollingSubscription = undefined;
  }

  getAlerts(): Observable<Alert[]> {
    return this.http.get<Alert[]>(this.API_URL);
  }

  getActiveAlerts(): Observable<Alert[]> {
    return this.http.get<Alert[]>(`${this.API_URL}/active`);
  }

  acknowledgeAlert(id: number): Observable<any> {
    return this.http.post(`${this.API_URL}/${id}/acknowledge`, {}).pipe(
      tap(() => this.refresh())
    );
  }

  scheduleRepair(alertId: number, technicianName: string): Observable<any> {
    return this.http.post<any>(`${this.API_URL}/${alertId}/schedule`, { technicianName }).pipe(
      tap(() => this.refresh())
    );
  }

  completeRepair(alertId: number): Observable<void> {
    return this.http.post<void>(`${this.API_URL}/${alertId}/complete`, {}).pipe(
      tap(() => this.refresh())
    );
  }

  refresh() {
    this.getActiveAlerts().subscribe(alerts => this.activeAlertsSubject.next(alerts));
  }
}
