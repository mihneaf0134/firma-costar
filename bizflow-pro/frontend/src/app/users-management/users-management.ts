import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { environment } from '../environment';

interface UserType {
  id: number;
  type: string;
}

interface Company {
  id: number;
  name: string;
  createdAt: string;
  fiscalYearStartMonth: number;
}

interface User {
  id: number;
  username: string;
  email: string;
  hashedPass: string;
  firstName: string;
  lastName: string;
  createdAt: string;
  type: UserType;
  company: Company;
}

@Component({
  selector: 'app-users-management',
  imports: [CommonModule],
  templateUrl: './users-management.html',
  styleUrl: './users-management.scss',
})
export class UsersManagementComponent implements OnInit {
  users: User[] = [];
  isLoading = true;
  errorMessage = '';

  private apiUrl = environment.apiUrl;

  constructor(private http: HttpClient) {}

  ngOnInit(): void {
    this.loadUsers();
  }

  loadUsers(): void {
    this.isLoading = true;
    this.errorMessage = '';

    this.http.get<User[]>(this.apiUrl + 'api/user').subscribe({
      next: (data) => {
        this.users = data.filter(user => user.username != null);
        this.isLoading = false;
      },
      error: (error) => {
        console.error('Error loading users:', error);
        this.errorMessage = 'Eroare la încărcarea utilizatorilor.';
        this.isLoading = false;
      }
    });
  }

  formatDate(dateString: string): string {
    const date = new Date(dateString);
    return date.toLocaleDateString('ro-RO');
  }
}
