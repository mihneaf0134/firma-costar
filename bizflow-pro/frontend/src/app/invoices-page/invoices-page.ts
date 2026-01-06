import {Component, OnInit} from '@angular/core';
import {CommonModule} from '@angular/common';
import {environment} from '../environment';
import {HttpClient} from '@angular/common/http';

interface Invoice {
  id: number;
  invoiceNumber: string;
  issueDate: string;
  amount: number;
  status: 'PAID' | 'UNPAID';
  companyId: number;
}
@Component({
  selector: 'app-invoices-page',
  imports: [CommonModule],
  templateUrl: './invoices-page.html',
  styleUrl: './invoices-page.scss',
})
export class InvoicesPageComponent implements OnInit{
  invoices: Invoice[] =[];
  isLoading = true;
  errorMessage = '';

  private currentCompanyId: number = 2;
  private apiUrl = environment.apiUrl;

  constructor(private http: HttpClient) {}

  ngOnInit(): void {
    this.loadInvoices();
  }

  loadInvoices(): void {
    this.isLoading = true;
    this.errorMessage = '';

    this.http.get<Invoice[]>(this.apiUrl + 'invoices',{
      params: {
        companyId: this.currentCompanyId.toString()
      }
    }).subscribe({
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
}
