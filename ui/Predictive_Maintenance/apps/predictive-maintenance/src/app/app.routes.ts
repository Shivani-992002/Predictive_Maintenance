import { Route } from '@angular/router';
import { authGuard } from '@pm-monorepo/data-access';

export const appRoutes: Route[] = [
  // ✅ Default route → redirect to login
  {
    path: '',
    pathMatch: 'full',
    redirectTo: 'login'
  },

  // ✅ Login route (no guard)
  {
    path: 'login',
    loadComponent: () =>
      import('@pm-monorepo/login').then((m) => m.Login)
  },

  // ✅ Protected routes
  {
    path: 'dashboard',
    canActivate: [authGuard],
    loadComponent: () =>
      import('@pm-monorepo/dashboard').then((m) => m.Dashboard)
  },
  {
    path: 'alerts',
    canActivate: [authGuard],
    loadComponent: () =>
      import('@pm-monorepo/alerts').then((m) => m.Alerts)
  },
  {
    path: 'assets',
    canActivate: [authGuard],
    loadComponent: () =>
      import('@pm-monorepo/assets').then((m) => m.Assets)
  },

  // ✅ Optional: fallback route (important for unknown URLs)
  {
    path: '**',
    redirectTo: 'login'
  }
];