import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService, PersonaService } from '@pm-monorepo/data-access';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'lib-login',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './login.html',
  styleUrl: './login.css',
})
export class Login {
  private authService = inject(AuthService);
  private personaService = inject(PersonaService);
  private router = inject(Router);

  username = '';
  password = '';
  loading = false;
  errorMessage = '';

  onSubmit() {
    if (!this.username || !this.password) {
      this.errorMessage = 'Please enter username and password';
      return;
    }

    this.loading = true;
    this.errorMessage = '';

    this.authService.login({ username: this.username, password: this.password }).subscribe({
      next: (data: any) => {
        this.loading = false;
        console.log('Login successful', data);
        
        // Data contains roles from JwtResponse
        if (data.roles) {
          this.personaService.setPersonaFromRoles(data.roles);
        }

        this.router.navigate(['/dashboard']);
      },
      error: (err: any) => {
        this.loading = false;
        this.errorMessage = err.error?.message || 'Login failed. Please check your credentials.';
        console.error('Login error', err);
      }
    });
  }

  onForgotPassword() {
    console.log('Forgot password clicked');
  }
}
