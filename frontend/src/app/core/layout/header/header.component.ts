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

  constructor(private http: HttpClient, private authService: AuthService, private router: Router) {}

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
    if (!this.searchQuery.trim()) {
      this.searchResults = null;
      return;
    }
    this.http.get(`/api/v1/search?q=${encodeURIComponent(this.searchQuery)}`)
      .subscribe(res => {
        this.searchResults = res;
      });
  }
  
  clearSearch() {
    this.searchQuery = '';
    this.searchResults = null;
  }

  onBlur() {
    // Delay hiding so clicks on dropdown items can register first
    setTimeout(() => {
      this.searchResults = null;
    }, 200);
  }

  logout() {
    this.authService.logout();
    this.router.navigate(['/login']);
  }
}
