import {Component, OnInit} from '@angular/core';
import {CommonModule} from '@angular/common';
import {environment} from '../environment';
import {HttpClient} from '@angular/common/http';
import {EditFinancialRecord} from '../edit-financial-record/edit-financial-record';
import {MatDialog, MatDialogModule} from '@angular/material/dialog';
import {BaseChartDirective} from 'ng2-charts';
import {ChartConfiguration, ChartType} from 'chart.js';
import {AuthService} from '../services/auth.service';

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
  imports: [CommonModule, MatDialogModule, BaseChartDirective],
  templateUrl: './finance-page.html',
  styleUrl: './finance-page.scss',
})
export class FinancePageComponent implements OnInit{
  records:FinancialRecord[]=[];
  stats: DashboardStats | null = null;
  isLoading = true;
  errorMessage = '';
  isDirector = false;

  // Chart configuration
  public lineChartType: ChartType = 'line';
  public lineChartData: ChartConfiguration['data'] = {
    labels: [],
    datasets: []
  };
  public lineChartOptions: ChartConfiguration['options'] = {
    responsive: true,
    maintainAspectRatio: false,
    plugins: {
      legend: {
        display: true,
        position: 'top',
      },
      title: {
        display: false
      }
    },
    scales: {
      x: {
        display: true,
        title: {
          display: true,
          text: 'Luna'
        }
      },
      y: {
        display: true,
        title: {
          display: true,
          text: 'RON'
        }
      }
    }
  };

  private apiUrl = environment.apiUrl;
  constructor(private http: HttpClient, private dialog:MatDialog, private authService: AuthService) {
    this.isDirector = this.authService.getRole().toLowerCase() === 'director';
  }

  ngOnInit(): void {
    this.loadFinanceData();
  }

  public loadFinanceData() {
    this.isLoading = true;

    this.http.get<DashboardStats>(`${this.apiUrl}financials/dashboard`).subscribe({
      next: (data) => {
        this.stats = data;
        this.updateChartData(data);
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

  private updateChartData(stats: DashboardStats) {
    this.lineChartData = {
      labels: stats.chartLabels || [],
      datasets: [
        {
          data: stats.revenueData || [],
          label: 'Venituri',
          fill: false,
          tension: 0.4,
          borderColor: '#4caf50',
          backgroundColor: 'rgba(76, 175, 80, 0.2)',
          pointBackgroundColor: '#4caf50',
          pointBorderColor: '#fff',
          pointHoverBackgroundColor: '#fff',
          pointHoverBorderColor: '#4caf50'
        },
        {
          data: stats.spendData || [],
          label: 'Cheltuieli',
          fill: false,
          tension: 0.4,
          borderColor: '#f44336',
          backgroundColor: 'rgba(244, 67, 54, 0.2)',
          pointBackgroundColor: '#f44336',
          pointBorderColor: '#fff',
          pointHoverBackgroundColor: '#fff',
          pointHoverBorderColor: '#f44336'
        },
        {
          data: stats.profitData || [],
          label: 'Profit',
          fill: true,
          tension: 0.4,
          borderColor: '#2196f3',
          backgroundColor: 'rgba(33, 150, 243, 0.2)',
          pointBackgroundColor: '#2196f3',
          pointBorderColor: '#fff',
          pointHoverBackgroundColor: '#fff',
          pointHoverBorderColor: '#2196f3'
        }
      ]
    };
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
