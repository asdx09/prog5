import { Injectable } from '@angular/core';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private key = 'auth';
  setCredentials(u: string, p: string) { sessionStorage.setItem(this.key, btoa(`${u}:${p}`)); }
  getToken() { return sessionStorage.getItem(this.key); }
  isLoggedIn() { return !!this.getToken(); }
  logout() { sessionStorage.removeItem(this.key); }
}
