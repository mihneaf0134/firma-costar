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

  register(userData: any): Observable<string> {
    return this.http.post(this.apiUrl + environment.registerUri, userData, { responseType: 'text' });
  }
  login(userData: any): Observable<string>{
    return this.http.post(this.apiUrl + environment.loginUri, userData, {responseType: 'text'});
  }
}
