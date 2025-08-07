import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private baseUrl = 'http://localhost:8080/auth'; // adapte à ton backend
  private tokenKey = 'token';

  constructor(private http: HttpClient) {}

  // 🔐 Login method
  login(email: string, password: string): Observable<any> {
    return this.http.post(`${this.baseUrl}/login`, { email, password });
  }

  // ✅ Save token after login
  saveToken(token: string): void {
    localStorage.setItem(this.tokenKey, token);
  }

  // 🔄 Get token (needed by JwtInterceptor)
  getToken(): string | null {
    return localStorage.getItem(this.tokenKey);
  }

  // 🚪 Clear token on logout
  logout(): void {
    localStorage.removeItem(this.tokenKey);
  }

  // 🟢 Check login status
  isLoggedIn(): boolean {
    return this.getToken() !== null;
  }
}
