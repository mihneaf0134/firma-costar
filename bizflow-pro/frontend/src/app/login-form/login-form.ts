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
    userName: '',
    passWord: '',
  }

  constructor(private authService: AuthService) {}

  onSubmit(){
    const LoginDTO = {
      email: this.loginData.userName,
      password: this.loginData.passWord,
    };
    this.authService.login(LoginDTO).subscribe({
      error: (error: any) => {
        console.error('Login error:', error);
      }
    });
  }
}
