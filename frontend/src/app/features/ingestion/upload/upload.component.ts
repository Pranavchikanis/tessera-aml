import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient, HttpEventType } from '@angular/common/http';
import { Router, RouterModule } from '@angular/router';

@Component({
  selector: 'app-upload',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './upload.component.html',
  styleUrls: ['./upload.component.css']
})
export class UploadComponent {
  selectedFile: File | null = null;
  uploadProgress = 0;
  batchId = '';
  csvColumns: string[] = [];
  previewRows: any[] = [];
  
  dbColumns = [
    { id: 'transaction_reference', label: 'Transaction Reference' },
    { id: 'sender_account_id', label: 'Sender Account ID' },
    { id: 'receiver_account_id', label: 'Receiver Account ID' },
    { id: 'amount', label: 'Amount' },
    { id: 'tx_timestamp', label: 'Transaction Date' }
  ];
  
  schemaMapping: { [key: string]: string } = {};
  
  toastMessage = '';
  isSuccess = false;

  constructor(private http: HttpClient, private router: Router) {}

  onFileSelected(event: any) {
    this.selectedFile = event.target.files[0];
  }

  onUpload() {
    if (!this.selectedFile) return;

    const formData = new FormData();
    formData.append('file', this.selectedFile);

    this.http.post<any>('/api/v1/ingestion/upload', formData, {
      reportProgress: true,
      observe: 'events'
    }).subscribe({
      next: (event) => {
        if (event.type === HttpEventType.UploadProgress && event.total) {
          this.uploadProgress = Math.round(100 * (event.loaded / event.total));
        } else if (event.type === HttpEventType.Response) {
          this.batchId = event.body.batchId;
          this.csvColumns = event.body.columns;
          this.previewRows = event.body.previewRows;
          this.showToast('File uploaded successfully. Please map the schema.', true);
        }
      },
      error: (err) => {
        this.showToast('Upload failed: ' + (err.error?.message || 'Unknown error'), false);
        this.uploadProgress = 0;
      }
    });
  }

  onSubmitMapping() {
    if (Object.keys(this.schemaMapping).length < this.dbColumns.length) {
      this.showToast('Please map all columns before submitting.', false);
      return;
    }

    const payload = {
      batchId: this.batchId,
      mapping: this.schemaMapping
    };

    this.http.post('/api/v1/ingestion/map-schema', payload).subscribe({
      next: () => {
        this.showToast('Batch processing started successfully!', true);
        setTimeout(() => this.router.navigate(['/dashboard']), 2000);
      },
      error: (err) => {
        this.showToast('Mapping submission failed.', false);
      }
    });
  }

  showToast(msg: string, success: boolean) {
    this.toastMessage = msg;
    this.isSuccess = success;
    setTimeout(() => this.toastMessage = '', 5000);
  }
}
