import { Component, HostListener, ViewChild, ElementRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-header',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './header.component.html',
  styleUrls: ['./header.component.css']
})
export class HeaderComponent {
  @ViewChild('searchInput') searchInput!: ElementRef;
  
  searchQuery = '';
  searchResults: any = null;
  showFilters = false;
  filters = {
    customerName: '',
    transactionReference: '',
    minAmount: null,
    maxAmount: null,
    startDate: '',
    endDate: ''
  };
  
  notifications: any[] = [];
  unreadCount = 0;
  showNotifications = false;
  notificationInterval: any;

  constructor(private http: HttpClient, private authService: AuthService, private router: Router) {}

  ngOnInit() {
    this.fetchNotifications();
    this.notificationInterval = setInterval(() => this.fetchNotifications(), 30000); // poll every 30s
  }

  ngOnDestroy() {
    if (this.notificationInterval) {
      clearInterval(this.notificationInterval);
    }
  }

  @HostListener('window:keyup', ['$event'])
  keyEvent(event: KeyboardEvent) {
    if (event.key === '/') {
      if (document.activeElement !== this.searchInput.nativeElement) {
        this.searchInput.nativeElement.focus();
        event.preventDefault();
      }
    }
  }

  onSearch() {
    if (!this.searchQuery.trim() && !this.isFilterActive()) {
      this.searchResults = null;
      return;
    }
    
    if (this.isFilterActive()) {
      this.http.post('/api/v1/search/filter', this.filters).subscribe(res => {
        this.searchResults = res;
        this.showFilters = false;
      });
    } else {
      this.http.get(`/api/v1/search?q=${encodeURIComponent(this.searchQuery)}`).subscribe(res => {
        this.searchResults = res;
      });
    }
  }

  isFilterActive(): boolean {
    return !!(this.filters.customerName || this.filters.transactionReference || 
             this.filters.minAmount || this.filters.maxAmount || 
             this.filters.startDate || this.filters.endDate);
  }
  
  toggleFilters() {
    this.showFilters = !this.showFilters;
    if (this.showFilters) {
      this.searchResults = null;
    }
  }

  clearSearch() {
    this.searchQuery = '';
    this.searchResults = null;
    this.filters = { customerName: '', transactionReference: '', minAmount: null, maxAmount: null, startDate: '', endDate: '' };
  }

  onBlur() {
    // Delay hiding so clicks on dropdown items can register first
    setTimeout(() => {
      this.searchResults = null;
    }, 200);
  }
  
  fetchNotifications() {
    this.http.get<any[]>('/api/v1/notifications').subscribe({
      next: (data) => {
        this.notifications = data;
        this.unreadCount = this.notifications.filter(n => !n.isRead).length;
      }
    });
  }

  toggleNotifications() {
    this.showNotifications = !this.showNotifications;
    this.showFilters = false;
    this.searchResults = null;
  }

  markAsRead(notification: any) {
    if (notification.isRead) return;
    this.http.put(`/api/v1/notifications/${notification.id}/read`, {}).subscribe(() => {
      notification.isRead = true;
      this.unreadCount = Math.max(0, this.unreadCount - 1);
    });
  }

  logout() {
    this.authService.logout();
    this.router.navigate(['/login']);
  }
}
