import {CommonModule} from '@angular/common';
import {Component, Inject, OnInit} from '@angular/core';
import {FormBuilder, FormGroup, ReactiveFormsModule, Validators} from '@angular/forms';
import {MAT_DIALOG_DATA, MatDialogModule, MatDialogRef} from '@angular/material/dialog';
import {MatFormFieldModule} from '@angular/material/form-field';
import {MatInputModule} from '@angular/material/input';
import {MatButtonModule} from '@angular/material/button';
import {MatSelectModule} from '@angular/material/select';
import {MatDatepickerModule} from '@angular/material/datepicker';
import {MatNativeDateModule} from '@angular/material/core';
import {environment} from '../environment';
import {HttpClient} from '@angular/common/http';


@Component({
  selector: 'app-add-invoice',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule,
    MatDialogModule,
    MatFormFieldModule,
    MatInputModule,
    MatButtonModule,
    MatSelectModule,
    MatDatepickerModule,
    MatNativeDateModule
  ],
  templateUrl: './add-invoice.html',
  styleUrl: './add-invoice.scss',
})
export class AddInvoice implements OnInit{
  invoiceForm: FormGroup;
  private apiUrl = environment.apiUrl;
  isEditMode = false;

  constructor(
    private fb: FormBuilder,
    private http: HttpClient,
    private dialogRef: MatDialogRef<AddInvoice>,
    @Inject(MAT_DIALOG_DATA) public data:any
  ) {
    this.invoiceForm = this.fb.group({
      invoiceNumber: ['', Validators.required],
      issueDate: [new Date().toISOString().split('T')[0], Validators.required],
      amount: [0, [Validators.required, Validators.min(0.01)]],
      status: ['UNPAID', Validators.required]
    });
  }

  ngOnInit(): void {
    if (this.data) {
      this.isEditMode = true;
      this.invoiceForm.patchValue(this.data);
    }
  }

  onSubmit() {
    if (this.invoiceForm.valid) {
      if (this.isEditMode) {
        this.http.put(`${this.apiUrl}invoices/${this.data.id}`, this.invoiceForm.value).subscribe({
          next: () => this.dialogRef.close(true),
          error: (err) => alert('Eroare la modificare!')
        });
      } else {
        this.http.post(`${this.apiUrl}invoices`, this.invoiceForm.value).subscribe({
          next: () => this.dialogRef.close(true),
          error: (err) => alert('Eroare la salvare!')
        });
      }
    }
  }

  onCancel() {
    this.dialogRef.close(false);
  }
}
