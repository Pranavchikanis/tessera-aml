import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { ActivatedRoute, RouterModule } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { QuillModule } from 'ngx-quill';

@Component({
  selector: 'app-case-dossier',
  standalone: true,
  imports: [CommonModule, RouterModule, FormsModule, QuillModule],
  templateUrl: './case-dossier.component.html',
  styleUrls: ['./case-dossier.component.css']
})
export class CaseDossierComponent implements OnInit {
  caseId: number = 0;
  invCase: any = null;
  
  newNoteText: string = '';
  
  // Tabs: 'OVERVIEW', 'EVIDENCE', 'NETWORK'
  activeTab: string = 'OVERVIEW';

  constructor(
    private http: HttpClient,
    private route: ActivatedRoute
  ) {}

  ngOnInit(): void {
    this.route.params.subscribe(params => {
      this.caseId = +params['id'];
      this.loadCase();
    });
  }

  loadCase() {
    this.http.get<any>(`/api/v1/cases/${this.caseId}`).subscribe({
      next: (data) => this.invCase = data,
      error: (err) => console.error('Error loading case', err)
    });
  }

  showStatusModal = false;
  pendingStatus = '';
  statusJustification = '';
  modalError = '';

  openStatusModal(status: string) {
    this.pendingStatus = status;
    this.statusJustification = '';
    this.modalError = '';
    this.showStatusModal = true;
  }

  closeStatusModal() {
    this.showStatusModal = false;
    this.pendingStatus = '';
  }

  confirmStatusUpdate() {
    if (this.statusJustification.length < 15) {
      this.modalError = 'Justification must be at least 15 characters.';
      return;
    }
    
    this.http.put<any>(`/api/v1/cases/${this.caseId}/status`, { status: this.pendingStatus }).subscribe({
      next: (data) => {
        this.invCase = data;
        
        // After status is updated, add the note automatically
        this.http.post<any>(`/api/v1/cases/${this.caseId}/notes`, {
          noteText: `<strong>Status Changed to ${this.pendingStatus}</strong><br/>Rationale: ${this.statusJustification}`
        }).subscribe({
          next: (note) => {
             this.invCase.notes.push(note);
             this.closeStatusModal();
          },
          error: (err) => {
             console.error('Error adding rationale note', err);
             this.closeStatusModal(); // Close it anyway since status updated
          }
        });
      },
      error: (err) => {
        this.modalError = err.error?.message || 'Error updating status';
      }
    });
  }

  addNote() {
    if (!this.newNoteText.trim()) return;
    
    this.http.post<any>(`/api/v1/cases/${this.caseId}/notes`, {
      noteText: this.newNoteText
    }).subscribe({
      next: (note) => {
        this.invCase.notes.push(note);
        this.newNoteText = '';
      },
      error: (err) => console.error('Error adding note', err)
    });
  }

  isExporting = false;

  exportSar() {
    this.isExporting = true;
    this.http.get(`/api/v1/reports/sar/${this.caseId}/export`, {
      responseType: 'blob'
    }).subscribe({
      next: (blob) => {
        const url = window.URL.createObjectURL(blob);
        const a = document.createElement('a');
        a.href = url;
        a.download = `SAR_Report_${this.caseId}.pdf`;
        document.body.appendChild(a);
        a.click();
        document.body.removeChild(a);
        window.URL.revokeObjectURL(url);
        
        // Show success toast (using basic alert for now, or you can use a toast service)
        alert('SAR PDF Generated Successfully');
        this.isExporting = false;
      },
      error: (err) => {
        console.error('Export failed', err);
        alert('Failed to generate SAR PDF');
        this.isExporting = false;
      }
    });
  }

  // SAR Verification
  isVerifying = false;
  verificationResult: boolean | null = null;
  verificationError = '';

  verifySar(event: any) {
    const file = event.target.files[0];
    if (!file) return;

    this.isVerifying = true;
    this.verificationResult = null;
    this.verificationError = '';

    const formData = new FormData();
    formData.append('file', file);

    this.http.post<boolean>(`/api/v1/cases/${this.caseId}/verify-sar`, formData).subscribe({
      next: (matches) => {
        this.verificationResult = matches;
        this.isVerifying = false;
        // Reset file input
        event.target.value = '';
      },
      error: (err) => {
        console.error('Verification failed', err);
        this.verificationError = 'Verification failed. ' + (err.error?.message || 'Server error.');
        this.isVerifying = false;
        event.target.value = '';
      }
    });
  }
}
