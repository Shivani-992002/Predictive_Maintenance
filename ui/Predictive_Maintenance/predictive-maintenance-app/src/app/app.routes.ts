import { Route } from '@angular/router';
import { Shell } from './shell';
import { authGuard } from '@pm-monorepo/data-access';

export const appRoutes: Route[] = [
  {
    path: 'login',
    loadComponent: () => import('@pm-monorepo/login').then(m => m.Login),
  },
  {
    path: '',
    component: Shell,
    canActivate: [authGuard],
    children: [
      {
        path: 'dashboard',
        loadComponent: () => import('@pm-monorepo/dashboard').then(m => m.Dashboard),
      },
      {
        path: 'assets',
        loadComponent: () => import('@pm-monorepo/assets').then(m => m.Assets),
      },
      {
        path: 'analytics',
        loadComponent: () => import('@pm-monorepo/analytics').then(m => m.Analytics),
      },
      {
        path: 'alerts',
        loadComponent: () => import('@pm-monorepo/alerts').then(m => m.Alerts),
      },
      {
        path: '',
        redirectTo: 'dashboard',
        pathMatch: 'full',
      },
    ],
  },
];
