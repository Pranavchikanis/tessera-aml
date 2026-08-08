import { Component, OnInit } from '@angular/core';
import { CommonModule, DatePipe } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { HeaderComponent } from '../../../core/layout/header/header.component';
import { SidebarComponent } from '../../../core/layout/sidebar/sidebar.component';

@Component({
  selector: 'app-audit-log',
  standalone: true,
  imports: [CommonModule, HeaderComponent, SidebarComponent],
  providers: [DatePipe],
  templateUrl: './audit-log.component.html',
  styleUrls: ['./audit-log.component.css']
})
export class AuditLogComponent implements OnInit {
  auditLogs: any[] = [];
  loading = false;
  error = '';
  selectedLog: any = null;

  constructor(private http: HttpClient) {}

  ngOnInit(): void {
    this.fetchAuditLogs();
  }

  fetchAuditLogs() {
    this.loading = true;
    this.http.get<any[]>('/api/v1/audit/logs').subscribe({
      next: (data) => {
        // Parse payload strings to JSON objects for prettier display if possible
        this.auditLogs = data.map(log => {
          try { log.parsedBefore = log.payloadBefore ? JSON.parse(log.payloadBefore) : null; } catch(e) {}
          try { log.parsedAfter = log.payloadAfter ? JSON.parse(log.payloadAfter) : null; } catch(e) {}
          return log;
        });
        this.loading = false;
      },
      error: (err) => {
        this.error = 'Failed to load audit logs. Check permissions.';
        this.loading = false;
      }
    });
  }

  openViewModal(log: any) {
    this.selectedLog = log;
  }

  closeViewModal() {
    this.selectedLog = null;
  }

  formatJson(obj: any): string {
    if (!obj) return 'N/A';
    return JSON.stringify(obj, null, 2);
  }
}
