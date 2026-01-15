import {Component, OnInit} from '@angular/core';
import {CommonModule} from '@angular/common';
import {environment} from '../environment';
import {HttpClient} from '@angular/common/http';
import {MatDialog, MatDialogModule} from '@angular/material/dialog';
import {AddInvoice} from '../add-invoice/add-invoice';
import {AuthService} from '../services/auth.service';

interface Invoice {
  id: number;
  invoiceNumber: string;
  issueDate: string;
  amount: number;
  status: 'PAID' | 'UNPAID';
}
@Component({
  selector: 'app-invoices-page',
  standalone:true,
  imports: [CommonModule,MatDialogModule],
  templateUrl: './invoices-page.html',
  styleUrl: './invoices-page.scss',
})
export class InvoicesPageComponent implements OnInit{
  invoices: Invoice[] =[];
  isLoading = true;
  errorMessage = '';
  isDirector = false;

  private apiUrl = environment.apiUrl;

  constructor(private http: HttpClient, private dialog: MatDialog, private authService: AuthService) {
    this.isDirector = this.authService.getRole().toLowerCase() === 'director';
  }

  ngOnInit(): void {
    this.loadInvoices();
  }

  loadInvoices(): void {
    this.isLoading = true;
    this.errorMessage = '';

    this.http.get<Invoice[]>(`${this.apiUrl}invoices`).subscribe({
      next: (data) => {
        this.invoices = data;
        this.isLoading = false;
      },
        error: (error) => {
        console.error('Error loading invoices:', error);
        this.errorMessage = 'Eroare la încărcarea facturilor.';
        this.isLoading = false;
      }
    });
  }
  formatDate(dateString: string): string {
    const date = new Date(dateString);
    return date.toLocaleDateString('ro-RO');
  }

  getStatusClass(status: string): string {
    return status === 'PAID' ? 'status-paid' : 'status-unpaid';
  }

  deleteInvoice(id: number): void {
    if (confirm('Sigur doriți să ștergeți această factură?')) {
      this.http.delete(`${this.apiUrl}invoices/${id}`).subscribe({
        next: () => {
          this.loadInvoices();
        },
        error: (err) => {
          console.error('Eroare la ștergere:', err);
          alert('Eroare la ștergerea facturii.');
        }
      });
    }
  }

  openAddInvoiceDialog(invoice?:any) {
    const dialogRef = this.dialog.open(AddInvoice, {
      width: '400px',
      disableClose: true,
      data:invoice
    });

    dialogRef.afterClosed().subscribe(result => {
      if (result === true) {
        this.loadInvoices();
      }
    });
  }
}
