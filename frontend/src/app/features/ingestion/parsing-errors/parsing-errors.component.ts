import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { ActivatedRoute, RouterModule } from '@angular/router';

@Component({
  selector: 'app-parsing-errors',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './parsing-errors.component.html',
  styleUrls: ['./parsing-errors.component.css']
})
export class ParsingErrorsComponent implements OnInit {
  errors: any[] = [];
  batchId: string | null = null;
  loading: boolean = true;

  constructor(private http: HttpClient, private route: ActivatedRoute) {}

  ngOnInit(): void {
    this.route.queryParams.subscribe(params => {
      this.batchId = params['batchId'] || null;
      this.loadErrors();
    });
  }

  loadErrors() {
    this.loading = true;
    let url = '/api/v1/ingestion/errors';
    if (this.batchId) {
      url += `?batchId=${this.batchId}`;
    }
    this.http.get<any[]>(url).subscribe({
      next: (data) => {
        this.errors = data;
        this.loading = false;
      },
      error: () => {
        this.loading = false;
      }
    });
  }
}
