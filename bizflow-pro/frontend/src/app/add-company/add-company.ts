import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { MatDialogRef, MatDialogModule } from '@angular/material/dialog';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { HttpClient } from '@angular/common/http';
import { environment } from '../environment';

@Component({
  selector: 'app-add-company',
  imports: [ CommonModule,
    ReactiveFormsModule,
    MatDialogModule,
    MatFormFieldModule,
    MatInputModule,
    MatButtonModule],
  templateUrl: './add-company.html',
  styleUrl: './add-company.scss',
})
export class AddCompany {
  companyForm: FormGroup;
  private apiUrl = environment.apiUrl;

  constructor(
    private fb: FormBuilder,
    private http: HttpClient,
    private dialogRef: MatDialogRef<AddCompany>
  ) {
    this.companyForm = this.fb.group({
      name: ['', Validators.required]
    });
  }

  onSubmit() {
    if (this.companyForm.valid) {
      const payload = {
        name: this.companyForm.value.name,
        fiscalYearStartMonth: 1
      };
      this.http.post(`${this.apiUrl}companies`, payload, this.companyForm.value).subscribe({
        next: (res) => {
          this.dialogRef.close(true);
        },
        error: (err) => {
          console.error('Eroare:', err);
          alert('Eroare la crearea firmei!');
        }
      });
    }
  }

  onCancel() {
    this.dialogRef.close(false);
  }
}

