import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { environment } from '../environment';
import { MatDialog, MatDialogModule } from '@angular/material/dialog';
import { MatButtonModule } from '@angular/material/button';
import { AddCompany } from '../add-company/add-company';

interface Company {
  id: number;
  name: string;
  createdAt: string;
  fiscalYearStartMonth: number;
}

@Component({
  selector: 'app-companies-management',
  standalone: true,
  imports: [CommonModule, MatDialogModule, MatButtonModule],
  templateUrl: './companies-management.html',
  styleUrl: './companies-management.scss',
})
export class CompaniesManagementComponent implements OnInit {
  companies: Company[] = [];
  isLoading = true;
  errorMessage = '';

  private apiUrl = environment.apiUrl;

  constructor(private http: HttpClient, private dialog: MatDialog) {}

  ngOnInit(): void {
    this.loadCompanies();
  }

  loadCompanies(): void {
    this.isLoading = true;
    this.errorMessage = '';

    this.http.get<Company[]>(`${this.apiUrl}companies`).subscribe({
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
    if (!dateString) return '-';
    const date = new Date(dateString);
    return date.toLocaleDateString('ro-RO');
  }

  openAddCompanyDialog() {
    const dialogRef = this.dialog.open(AddCompany, {
      width: '400px',
      disableClose: true
    });

    dialogRef.afterClosed().subscribe(result => {
      if (result === true) {
        this.loadCompanies();
      }
    });
  }
}
