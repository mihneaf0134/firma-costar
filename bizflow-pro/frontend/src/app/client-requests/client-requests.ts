import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { environment } from '../environment';

interface PendingRequest {
  email: string;
  firstName: string;
  lastName: string;
  companyName: string;
  role: string;
}

@Component({
  selector: 'app-client-requests',
  imports: [CommonModule],
  templateUrl: './client-requests.html',
  styleUrl: './client-requests.scss',
})
export class ClientRequestsComponent implements OnInit {
  pendingRequests: PendingRequest[] = [];
  isLoading = true;
  errorMessage = '';

  private apiUrl = environment.apiUrl;

  constructor(private http: HttpClient) {}

  ngOnInit(): void {
    this.loadPendingRequests();
  }

  loadPendingRequests(): void {
    this.isLoading = true;
    this.errorMessage = '';

    this.http.get<PendingRequest[]>(this.apiUrl + 'api/auth/pending-requests').subscribe({
      next: (data) => {
        this.pendingRequests = data;
        this.isLoading = false;
      },
      error: (error) => {
        console.error('Error loading pending requests:', error);
        this.errorMessage = 'Eroare la încărcarea cererilor.';
        this.isLoading = false;
      }
    });
  }

  acceptRequest(email: string): void {
    this.http.post(this.apiUrl + 'api/auth/accept_or_deny', { email, ok: true }).subscribe({
      next: () => {
        this.pendingRequests = this.pendingRequests.filter(r => r.email !== email);
      },
      error: (error) => {
        console.error('Error accepting request:', error);
      }
    });
  }

  denyRequest(email: string): void {
    this.http.post(this.apiUrl + 'auth/accept_or_deny', { email, ok: false }).subscribe({
      next: () => {
        this.pendingRequests = this.pendingRequests.filter(r => r.email !== email);
      },
      error: (error) => {
        console.error('Error denying request:', error);
      }
    });
  }
}
