import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';

export interface ResolutionCandidate {
  candidateId: number;
  sourceProfileId: number;
  sourceName: string;
  sourcePhone: string;
  sourceAddress: string;
  targetProfileId: number;
  targetName: string;
  targetPhone: string;
  targetAddress: string;
  matchScore: number;
}

@Component({
  selector: 'app-queue',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './queue.component.html',
  styleUrls: ['./queue.component.css']
})
export class QueueComponent implements OnInit {
  candidates: ResolutionCandidate[] = [];
  selectedCandidate: ResolutionCandidate | null = null;
  
  showModal = false;
  isApproving = false;
  justification = '';
  modalError = '';
  toastMessage = '';

  constructor(private http: HttpClient) {}

  ngOnInit(): void {
    this.loadCandidates();
  }

  loadCandidates() {
    this.http.get<ResolutionCandidate[]>('/api/v1/resolution/candidates')
      .subscribe({
        next: (data) => {
          this.candidates = data;
          if (this.candidates.length > 0 && !this.selectedCandidate) {
            this.selectedCandidate = this.candidates[0];
          } else if (this.candidates.length === 0) {
            this.selectedCandidate = null;
          }
        },
        error: (err) => {
          this.showToast('Failed to load candidates.');
        }
      });
  }

  selectCandidate(c: ResolutionCandidate) {
    this.selectedCandidate = c;
  }

  openModal(approve: boolean) {
    this.isApproving = approve;
    this.justification = '';
    this.modalError = '';
    this.showModal = true;
  }

  closeModal() {
    this.showModal = false;
  }

  submitDecision() {
    if (this.justification.length < 15) {
      this.modalError = 'Justification must be at least 15 characters.';
      return;
    }

    if (!this.selectedCandidate) return;

    const payload = {
      candidateId: this.selectedCandidate.candidateId,
      approve: this.isApproving,
      justification: this.justification
    };

    this.http.post('/api/v1/resolution/merge', payload)
      .subscribe({
        next: () => {
          this.showToast(this.isApproving ? 'Merge Approved!' : 'Match Rejected.');
          this.showModal = false;
          // Remove from list and re-select
          this.candidates = this.candidates.filter(c => c.candidateId !== this.selectedCandidate?.candidateId);
          this.selectedCandidate = this.candidates.length > 0 ? this.candidates[0] : null;
        },
        error: () => {
          this.modalError = 'Failed to submit decision. Please try again.';
        }
      });
  }

  isMatch(val1: string, val2: string): boolean {
    if (!val1 && !val2) return true;
    if (!val1 || !val2) return false;
    return val1.trim().toLowerCase() === val2.trim().toLowerCase();
  }

  showToast(msg: string) {
    this.toastMessage = msg;
    setTimeout(() => this.toastMessage = '', 3000);
  }
}
