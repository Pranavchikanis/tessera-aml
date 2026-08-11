import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';

@Component({
  selector: 'app-timeline-workspace',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './timeline-workspace.component.html',
  styleUrls: ['./timeline-workspace.component.css']
})
export class TimelineWorkspaceComponent implements OnInit {
  customerId: number = 1;
  events: any[] = [];
  activeCases: any[] = [];
  
  constructor(private http: HttpClient, private route: ActivatedRoute) {}

  ngOnInit(): void {
    this.route.queryParams.subscribe(params => {
      if (params['customerId']) {
        this.customerId = +params['customerId'];
        this.loadTimeline();
      }
    });
    this.loadActiveCases();
  }

  loadTimeline() {
    this.events = []; // Clear for visual refresh feedback
    this.http.get<any[]>(`/api/v1/timeline/events?customerId=${this.customerId}`)
      .subscribe({
        next: (data) => {
          this.events = data;
        }
      });
    this.loadActiveCases();
  }

  loadActiveCases() {
    this.http.get<any[]>('/api/v1/cases').subscribe({
      next: (cases) => {
        this.activeCases = cases.filter(c => c.status !== 'CLOSED');
      }
    });
  }

  tagToCase(ev: any, caseId: number) {
    if (!caseId) return;
    
    let txId = ev.id;
    if (typeof txId === 'string') {
      if (txId.startsWith('TX-')) {
        txId = parseInt(txId.substring(3));
      } else if (txId.startsWith('ALERT-')) {
        txId = parseInt(txId.substring(6));
      }
    }
    
    this.http.post(`/api/v1/cases/${caseId}/evidence`, {
      description: `Tagged Timeline Event: ${ev.title}`,
      transactionIds: [txId]
    }).subscribe({
      next: () => alert('Successfully tagged to case!'),
      error: (err) => alert('Failed to tag evidence')
    });
  }

  isExporting = false;

  exportLedger() {
    this.isExporting = true;
    this.http.get(`/api/v1/reports/ledger/${this.customerId}/export`, {
      responseType: 'blob'
    }).subscribe({
      next: (blob) => {
        const url = window.URL.createObjectURL(blob);
        const a = document.createElement('a');
        a.href = url;
        a.download = `Ledger_Customer_${this.customerId}.csv`;
        document.body.appendChild(a);
        a.click();
        document.body.removeChild(a);
        window.URL.revokeObjectURL(url);
        this.isExporting = false;
      },
      error: (err) => {
        console.error('Export failed', err);
        alert('Failed to generate Ledger CSV');
        this.isExporting = false;
      }
    });
  }
}
