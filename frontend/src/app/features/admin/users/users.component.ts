import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-users',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './users.component.html',
  styleUrls: ['./users.component.css']
})
export class UsersComponent implements OnInit {
  users: any[] = [];
  loading: boolean = true;
  
  newUser = { email: '', password: '', role: 'OPERATOR' };
  showCreateModal = false;
  
  isSubmitting = false;
  successMessage = '';
  errorMessage = '';

  constructor(private http: HttpClient) {}

  ngOnInit(): void {
    this.loadUsers();
  }

  loadUsers() {
    this.loading = true;
    this.http.get<any[]>('/api/v1/admin/users').subscribe({
      next: (data) => {
        this.users = data;
        this.loading = false;
      },
      error: () => this.loading = false
    });
  }

  createUser() {
    this.isSubmitting = true;
    this.clearMessages();
    this.http.post('/api/v1/admin/users', this.newUser).subscribe({
      next: () => {
        this.loadUsers();
        this.showCreateModal = false;
        this.newUser = { email: '', password: '', role: 'OPERATOR' };
        this.successMessage = 'User created successfully.';
        this.isSubmitting = false;
        setTimeout(() => this.clearMessages(), 5000);
      },
      error: (err) => {
        this.errorMessage = err.error?.message || 'Failed to create user. Email may already exist.';
        this.isSubmitting = false;
      }
    });
  }

  updateUser(user: any) {
    user.isSaving = true;
    this.clearMessages();
    this.http.put(`/api/v1/admin/users/${user.id}`, { role: user.role, isActive: user.isActive }).subscribe({
      next: () => {
        this.successMessage = `User ${user.email} updated successfully.`;
        user.isSaving = false;
        setTimeout(() => this.clearMessages(), 5000);
      },
      error: (err) => {
        this.errorMessage = err.error?.message || `Failed to update user ${user.email}.`;
        user.isSaving = false;
      }
    });
  }
  
  clearMessages() {
    this.successMessage = '';
    this.errorMessage = '';
  }
}
