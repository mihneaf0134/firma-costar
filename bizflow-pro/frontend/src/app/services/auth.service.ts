import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import {environment} from '../environment';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private apiUrl = environment.apiUrl;

  constructor(private http: HttpClient) { }

  //pt add user
  createUser(userData: any): Observable<any> {
    return this.http.post(`${this.apiUrl}auth/register`, userData, { responseType: 'text' });
  }

  getAllUsers(): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}users`);
  }

  register(userData: any): Observable<string> {
    return this.http.post(this.apiUrl + environment.registerUri, userData, { responseType: 'text' });
  }
  login(userData: any): Observable<{
    token: string,
    email: string,
    username: string,
    firstName: string,
    lastName: string,
    role: string,
  }> {

    return this.http.post<{
      token: string,
      email: string,
      username: string,
      firstName: string,
      lastName: string,
      role: string,
    }>(this.apiUrl + environment.loginUri, userData);
  }

  logout(): void {
    sessionStorage.removeItem('token');
    localStorage.removeItem('email');
    localStorage.removeItem('username');
    localStorage.removeItem('firstName');
    localStorage.removeItem('lastName');
    localStorage.removeItem('role');
  }

  getFirstName(): string {
    return localStorage.getItem('firstName') || 'Utilizator';
  }

  getRole(): string {
    return localStorage.getItem('role') || '';
  }

  isAdmin(): boolean {
    return this.getRole().toLowerCase() === 'admin';
  }

  isLoggedIn(): boolean {
    return !!sessionStorage.getItem('token');
  }
  deleteUser(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}users/${id}`);
  }
  updateUser(emailOrUser: string, updateData: any): Observable<any> {
    return this.http.patch(`${this.apiUrl}api/users`, {
      email: emailOrUser,
      userUpdateDTO: updateData
    });
  }
}
