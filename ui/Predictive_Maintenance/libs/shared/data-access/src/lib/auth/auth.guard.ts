import { inject } from '@angular/core';
import { Router, CanActivateFn } from '@angular/router';
import { AuthService } from './auth.service';

export const authGuard: CanActivateFn = () => {
  const authService = inject(AuthService);
  const router = inject(Router);
  const token = authService.getToken();

  console.log('AuthGuard: Checking token...', token ? 'Found' : 'Missing');

  if (token) {
    return true;
  }

  // Redirect to login page
  console.log('AuthGuard: Access denied. Redirecting to /login');
  router.navigate(['/login']);
  return false;
};
