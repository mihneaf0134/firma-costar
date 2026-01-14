import {Component, OnInit} from '@angular/core';
import {CommonModule} from '@angular/common';
import {environment} from '../environment';
import {HttpClient} from '@angular/common/http';
import {EditFinancialRecord} from '../edit-financial-record/edit-financial-record';
import {MatDialog, MatDialogModule} from '@angular/material/dialog';

interface FinancialRecord{
  id: number;
  reportingDate: string;
  currency: string;
  revenue: number;
  actualSpend: number;
  costSavings: number;
  status: string;
}

interface DashboardStats {
  totalRevenueYTD: number;
  netProfitYTD: number;
  totalSavingsYTD: number;
  projectedTaxLiability: number;
  chartLabels: string[];
  revenueData: number[];
  spendData: number[];
  profitData: number[];
}

@Component({
  selector: 'app-finance-page',
  standalone: true,
  imports: [CommonModule, MatDialogModule],
  templateUrl: './finance-page.html',
  styleUrl: './finance-page.scss',
})
export class FinancePageComponent implements OnInit{
  records:FinancialRecord[]=[];
  stats: DashboardStats | null = null;
  isLoading = true;
  errorMessage = '';

  private apiUrl = environment.apiUrl;
  constructor(private http: HttpClient, private dialog:MatDialog) {}

  ngOnInit(): void {
    this.loadFinanceData();
  }

  public loadFinanceData() {
    this.isLoading = true;

    this.http.get<DashboardStats>(`${this.apiUrl}financials/dashboard`).subscribe({
      next: (data) => {
        this.stats = data;
      },
      error: (err) => {
        console.error('Eroare la incarcarea datelor:', err);
        this.errorMessage = 'Nu s-au putut incarca datele.';
      }
    });

    this.http.get<FinancialRecord[]>(`${this.apiUrl}financials`).subscribe({
      next: (data) => {
        this.records = data;
        this.isLoading = false;
      },
      error: (err) => {
        console.error('Eroare la incarcarea rapoartelor:', err);
        this.errorMessage = 'Eroare la incarcarea listei de rapoarte.';
        this.isLoading = false;
      }
    });
  }

  formatMonth(dateString: string): string {
    const date = new Date(dateString);
    return date.toLocaleDateString('ro-RO', { month: 'short', year: 'numeric' });
  }

  openEditRecordDialog(record:any){
    const dialogRef = this.dialog.open(EditFinancialRecord, {
      width: '550px',
      disableClose: true,
      data: record
    });

    dialogRef.afterClosed().subscribe(result => {
      if (result === true) {
        this.loadFinanceData();
      }
    });
  }
}
