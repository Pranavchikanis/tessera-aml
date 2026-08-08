import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { RouterModule } from '@angular/router';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-case-list',
  standalone: true,
  imports: [CommonModule, RouterModule, FormsModule],
  templateUrl: './case-list.component.html',
  styleUrls: ['./case-list.component.css']
})
export class CaseListComponent implements OnInit {
  cases: any[] = [];
  newCaseTitle: string = '';
  newCasePriority: string = 'MEDIUM';
  showCreateModal: boolean = false;

  constructor(private http: HttpClient) {}

  ngOnInit(): void {
    this.loadCases();
  }

  loadCases() {
    this.http.get<any[]>('/api/v1/cases').subscribe({
      next: (data) => this.cases = data,
      error: (err) => console.error('Error loading cases', err)
    });
  }

  createCase() {
    if (!this.newCaseTitle.trim()) return;
    
    this.http.post<any>('/api/v1/cases', {
      title: this.newCaseTitle,
      priority: this.newCasePriority
    }).subscribe({
      next: (newCase) => {
        this.cases.push(newCase);
        this.showCreateModal = false;
        this.newCaseTitle = '';
        this.newCasePriority = 'MEDIUM';
      },
      error: (err) => console.error('Error creating case', err)
    });
  }
}
