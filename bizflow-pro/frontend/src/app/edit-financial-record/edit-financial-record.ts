import { Component, Inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { MAT_DIALOG_DATA, MatDialogModule, MatDialogRef } from '@angular/material/dialog';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { HttpClient } from '@angular/common/http';
import { environment } from '../environment';

@Component({
  selector: 'app-edit-financial-record',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule,
    MatDialogModule,
    MatFormFieldModule,
    MatInputModule,
    MatButtonModule
  ],
  templateUrl: './edit-financial-record.html',
  styleUrl: './edit-financial-record.scss'
})
export class EditFinancialRecord implements OnInit {
  financeForm: FormGroup;
  private apiUrl = environment.apiUrl;

  constructor(
    private fb: FormBuilder,
    private http: HttpClient,
    private dialogRef: MatDialogRef<EditFinancialRecord>,
    @Inject(MAT_DIALOG_DATA) public data: any
  ) {
    this.financeForm = this.fb.group({
      reportingDate: ['', Validators.required],
      revenue: [0, [Validators.required, Validators.min(0)]],
      cogs: [0, [Validators.required, Validators.min(0)]],
      opex: [0, [Validators.required, Validators.min(0)]],
      taxLiability: [0],
      taxesPaid: [0],
      budgetedSpend: [0, [Validators.required, Validators.min(0)]],
      currency: ['RON']
    });
  }

  ngOnInit(): void {
    if (this.data) {
      this.financeForm.patchValue(this.data);
    }
  }

  onSubmit() {
    if (this.financeForm.valid) {
      this.http.post(`${this.apiUrl}financials`, this.financeForm.value).subscribe({
        next: () => {
          this.dialogRef.close(true);
        },
        error: (err) => {
          console.error('Eroare la salvarea datelor', err);
          alert('Eroare la salvarea datelor financiare');
        }
      });
    }
  }

  onCancel() {
    this.dialogRef.close(false);
  }
}
