import { Component } from '@angular/core';
import {CommonModule} from '@angular/common';
import {FormsModule} from '@angular/forms';
import {AuthService} from '../services/auth.service';
import {HttpClientModule} from '@angular/common/http';

@Component({
  selector: 'app-login-form',
  imports: [CommonModule, FormsModule, HttpClientModule],
  templateUrl: './login-form.html',
  styleUrl: './login-form.scss',
  providers: [AuthService]
})
export class LoginFormComponent {
  loginData = {
    username: '',
    password: '',
  }

  constructor(private authService: AuthService) {}

  onSubmit() {
    const LoginDTO = {
      email: this.loginData.username,
      password: this.loginData.password,
    };

    this.authService.login(LoginDTO).subscribe({
      next: (loginResponse) => {
        localStorage.setItem('username', loginResponse.username);
        localStorage.setItem('email', loginResponse.email)
        localStorage.setItem('firstName', loginResponse.firstName);
        localStorage.setItem('lastName', loginResponse.lastName);
        localStorage.setItem('role', loginResponse.role);

        sessionStorage.setItem('token', loginResponse.token);

        window.location.href = '/';
      },
      error: (error) => {
        console.error('Login error:', error);
      }
    });
  }
}
