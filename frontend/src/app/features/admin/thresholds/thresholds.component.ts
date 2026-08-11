import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-thresholds',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './thresholds.component.html',
  styleUrls: ['./thresholds.component.css']
})
export class ThresholdsComponent implements OnInit {
  thresholds: any[] = [];
  loading: boolean = true;
  
  successMessage = '';
  errorMessage = '';

  constructor(private http: HttpClient) {}

  ngOnInit(): void {
    this.loadThresholds();
  }

  loadThresholds() {
    this.loading = true;
    this.http.get<any[]>('/api/v1/admin/thresholds').subscribe({
      next: (data) => {
        this.thresholds = data;
        this.loading = false;
      },
      error: () => this.loading = false
    });
  }

  updateThreshold(t: any) {
    t.isSaving = true;
    this.clearMessages();
    this.http.put(`/api/v1/admin/thresholds/${t.id}`, { thresholdValue: t.thresholdValue }).subscribe({
      next: () => {
        this.successMessage = `Threshold '${t.thresholdName}' updated successfully.`;
        t.isSaving = false;
        setTimeout(() => this.clearMessages(), 5000);
      },
      error: (err) => {
        this.errorMessage = err.error?.message || `Failed to update threshold '${t.thresholdName}'.`;
        t.isSaving = false;
      }
    });
  }

  clearMessages() {
    this.successMessage = '';
    this.errorMessage = '';
  }
}
