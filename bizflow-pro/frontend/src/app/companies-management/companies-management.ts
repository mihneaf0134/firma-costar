import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { environment } from '../environment';

interface Company {
  id: number;
  name: string;
  createdAt: string;
  fiscalYearStartMonth: number;
}

@Component({
  selector: 'app-companies-management',
  imports: [CommonModule],
  templateUrl: './companies-management.html',
  styleUrl: './companies-management.scss',
})
export class CompaniesManagementComponent implements OnInit {
  companies: Company[] = [];
  isLoading = true;
  errorMessage = '';

  private apiUrl = environment.apiUrl;

  constructor(private http: HttpClient) {}

  ngOnInit(): void {
    this.loadCompanies();
  }

  loadCompanies(): void {
    this.isLoading = true;
    this.errorMessage = '';

    this.http.get<Company[]>(this.apiUrl + 'companies').subscribe({
      next: (data) => {
        this.companies = data;
        this.isLoading = false;
      },
      error: (error) => {
        console.error('Error loading companies:', error);
        this.errorMessage = 'Eroare la încărcarea firmelor.';
        this.isLoading = false;
      }
    });
  }

  formatDate(dateString: string): string {
    const date = new Date(dateString);
    return date.toLocaleDateString('ro-RO');
  }
}
