import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';
import { AuthService } from '../services/auth.service'; // Ensure path is correct

@Component({
  selector: 'app-contact-form',
  standalone: true,
  imports: [CommonModule, FormsModule, HttpClientModule],
  templateUrl: './contact-form.html',
  styleUrl: './contact-form.scss',
  providers: [AuthService]
})
export class ContactFormComponent {

  formData = {
    name: '',
    prenume: '',
    email: '',
    company: '',
    role: 'contabil'
  };

  generatedPassword: string = '';
  errorMessage: string = '';

  constructor(private authService: AuthService) {}

  onSubmit() {
    this.errorMessage = '';


    const registrationDTO = {
      lastName: this.formData.name,
      firstName: this.formData.prenume,
      email: this.formData.email,
      companyName: this.formData.company,
      role: this.formData.role
    };

    this.authService.register(registrationDTO).subscribe({
      next: (responsePassword) => {
        this.generatedPassword = responsePassword;
      },
      error: (error) => {
        console.error('Registration error:', error);
        if (error.status === 403) {
          this.errorMessage = 'Acces refuzat (403). Verifică CORS în backend.';
        } else if (error.status === 404) {
          this.errorMessage = 'Adresa URL este greșită (404). Verifică environment.ts';
        } else if (error.status === 200) {
          this.errorMessage = 'Datele au fost salvate, dar a apărut o eroare de citire a răspunsului.';
        } else {
          this.errorMessage = 'A apărut o eroare la conectare: ' + (error.error || error.message);
        }
      }
    });
  }

  resetForm() {
    this.generatedPassword = '';
    this.formData = {
      name: '',
      prenume: '',
      email: '',
      company: '',
      role: 'contabil'
    };
  }
}
