import { Injectable, signal } from '@angular/core';

export type Persona = 'maintenance' | 'production' | 'executive';

@Injectable({
  providedIn: 'root',
})
export class PersonaService {
  private activePersona = signal<Persona>('maintenance');
  private isLocked = signal<boolean>(false);

  get currentPersona() {
    return this.activePersona();
  }

  get isPersonaLocked() {
    return this.isLocked();
  }

  setPersona(persona: Persona) {
    if (!this.isLocked()) {
      this.activePersona.set(persona);
    }
  }

  // Automatically set persona from Spring Security roles
  setPersonaFromRoles(roles: string[]) {
    if (roles.includes('ROLE_ADMIN')) {
      this.activePersona.set('executive');
      this.isLocked.set(false); // Admins can switch
    } else if (roles.includes('ROLE_TECHNICIAN')) {
      this.activePersona.set('maintenance');
      this.isLocked.set(true); // Techs locked to maintenance
    } else {
      this.activePersona.set('production');
      this.isLocked.set(true); // Managers locked to production
    }
  }
}
