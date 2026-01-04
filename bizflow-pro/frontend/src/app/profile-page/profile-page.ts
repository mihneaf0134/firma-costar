import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { MatCardModule } from '@angular/material/card';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatSnackBar, MatSnackBarModule } from '@angular/material/snack-bar';
import { AuthService } from '../services/auth.service';

@Component({
  selector: 'app-profile-page',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    MatCardModule,
    MatFormFieldModule,
    MatInputModule,
    MatButtonModule,
    MatIconModule,
    MatSnackBarModule
  ],
  templateUrl: './profile-page.html',
  styleUrls: ['./profile-page.scss']
})
export class ProfilePageComponent implements OnInit {
  email: string = '';
  currentPassword: string = '';
  newPassword: string = '';
  confirmPassword: string = '';
  hideCurrentPassword = true;
  hideNewPassword = true;
  hideConfirmPassword = true;

  constructor(
    private snackBar: MatSnackBar,
    private authService: AuthService,
    private router: Router
  ) {}

  ngOnInit(): void {
    if (!this.authService.isLoggedIn()) {
      this.router.navigate(['/login-form']);
      return;
    }
    this.email = localStorage.getItem('email') || '';
  }

  updateEmail(): void {
    if (!this.email) {
      this.showMessage('Vă rugăm să introduceți adresa de email.');
      return;
    }

    // TODO: Call API to update email
    localStorage.setItem('email', this.email);
    this.showMessage('Adresa de email a fost actualizată cu succes!');
  }

  updatePassword(): void {
    if (!this.currentPassword || !this.newPassword || !this.confirmPassword) {
      this.showMessage('Vă rugăm să completați toate câmpurile pentru parolă.');
      return;
    }

    if (this.newPassword !== this.confirmPassword) {
      this.showMessage('Parolele noi nu coincid.');
      return;
    }

    if (this.newPassword.length < 6) {
      this.showMessage('Parola nouă trebuie să aibă cel puțin 6 caractere.');
      return;
    }

    // TODO: Call API to update password
    this.showMessage('Parola a fost actualizată cu succes!');
    this.currentPassword = '';
    this.newPassword = '';
    this.confirmPassword = '';
  }

  private showMessage(message: string): void {
    this.snackBar.open(message, 'Închide', {
      duration: 3000,
      horizontalPosition: 'center',
      verticalPosition: 'top'
    });
  }
}
