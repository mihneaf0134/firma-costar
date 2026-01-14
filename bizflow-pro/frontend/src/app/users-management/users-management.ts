import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatDialog, MatDialogModule } from '@angular/material/dialog';
import { MatButtonModule } from '@angular/material/button';
import { AuthService } from '../services/auth.service';
import {AddUser} from '../add-user/add-user';
import { EditUser } from '../edit-user/edit-user';
import { MatSnackBar } from '@angular/material/snack-bar';


interface User {
  id: number;
  username: string;
  email: string;
  hashedPass: string;
  firstName: string;
  lastName: string;
  createdAt: string;
  role: string;
  companyName: string;
}

@Component({
  selector: 'app-users-management',
  standalone: true,
  imports: [
    CommonModule,
    MatDialogModule,
    MatButtonModule
  ],
  templateUrl: './users-management.html',
  styleUrl: './users-management.scss',
})
export class UsersManagementComponent implements OnInit {
  users: User[] = [];
  isLoading = true;
  errorMessage = '';

  constructor(
    private authService: AuthService,
    private dialog: MatDialog,
    private snackBar: MatSnackBar
  ) {}

  ngOnInit(): void {
    this.loadUsers();
  }

  loadUsers(): void {
    this.isLoading = true;
    this.errorMessage = '';

    this.authService.getAllUsers().subscribe({
      next: (data) => {
        this.users = data.filter((user: any) => user.username != null);
        this.isLoading = false;
      },
      error: (error) => {
        console.error('Error loading users:', error);
        this.errorMessage = 'Eroare la încărcarea utilizatorilor.';
        this.isLoading = false;
      }
    });
  }

  openAddUserDialog(): void {
    const dialogRef = this.dialog.open(AddUser, {
      width: '500px',
      disableClose: true
    });

    dialogRef.afterClosed().subscribe(result => {
      if (result === true) {
        this.loadUsers();
      }
    });
  }

  openEditUserDialog(user: User): void {
    const dialogRef = this.dialog.open(EditUser, {
      width: '500px',
      disableClose: true,
      data: user
    });

    dialogRef.afterClosed().subscribe(result => {
      if (result === true) {
        this.snackBar.open('Utilizator actualizat cu succes!', 'Închide', { duration: 3000 });
        this.loadUsers();
      }
    });
  }

  formatDate(dateString: string): string {
    if (!dateString) return '-';
    const date = new Date(dateString);
    return date.toLocaleDateString('ro-RO');
  }
  deleteUser(user: User): void {
    if (confirm(`Ești sigur că vrei să ștergi utilizatorul ${user.firstName} ${user.lastName}?`)) {
      this.authService.deleteUser(user.id).subscribe({
        next: () => {
          this.snackBar.open('Utilizator șters cu succes!', 'Închide', { duration: 3000 });
          this.loadUsers();
        },
        error: (err) => {
          console.error(err);
          this.snackBar.open('Eroare la ștergerea utilizatorului.', 'Închide', { duration: 3000 });
        }
      });
    }
  }
}
