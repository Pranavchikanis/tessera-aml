import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { NgChartsModule } from 'ng2-charts';
import { ChartConfiguration, ChartOptions, Chart, registerables } from 'chart.js';
import annotationPlugin from 'chartjs-plugin-annotation';

Chart.register(...registerables, annotationPlugin);

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, NgChartsModule],
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.css']
})
export class DashboardComponent implements OnInit {
  metrics: any = null;

  public pieChartOptions: ChartOptions<'pie'> = {
    responsive: true,
    plugins: {
      legend: { position: 'bottom', labels: { color: '#fff' } }
    }
  };
  public pieChartData: ChartConfiguration<'pie'>['data'] = { labels: [], datasets: [] };

  public barChartOptions: ChartOptions<'bar'> = {
    responsive: true,
    scales: {
      y: { ticks: { color: '#fff' }, grid: { color: 'rgba(255,255,255,0.1)' } },
      x: { ticks: { color: '#fff' }, grid: { color: 'rgba(255,255,255,0.1)' } }
    },
    plugins: {
      legend: { display: false },
      annotation: {
        annotations: {
          line1: {
            type: 'line',
            yMin: 50000,
            yMax: 50000,
            borderColor: 'crimson',
            borderWidth: 2,
            borderDash: [5, 5],
            label: {
              content: 'Statutory Threshold',
              display: true,
              position: 'center',
              backgroundColor: 'rgba(220, 20, 60, 0.8)',
              color: 'white'
            }
          }
        }
      }
    }
  };
  public barChartData: ChartConfiguration<'bar'>['data'] = { labels: [], datasets: [] };

  constructor(private http: HttpClient) {}

  ngOnInit() {
    this.http.get(`/api/v1/dashboard/metrics?t=${new Date().getTime()}`).subscribe({
      next: (res: any) => {
        this.metrics = res;
        
        this.pieChartData = {
          labels: res.crimeTypology.map((t: any) => t.typology),
          datasets: [{
            data: res.crimeTypology.map((t: any) => t.count),
            backgroundColor: ['#06b6d4', '#3b82f6', '#8b5cf6', '#f43f5e', '#10b981'],
            borderColor: '#0B0F19',
            borderWidth: 2
          }]
        };

        this.barChartData = {
          labels: res.velocity7Day.map((v: any) => v.txDate),
          datasets: [{
            data: res.velocity7Day.map((v: any) => v.totalAmount),
            backgroundColor: '#06b6d4',
            borderRadius: 4
          }]
        };
      },
      error: (err) => {
        console.error('Failed to load dashboard metrics', err);
      }
    });
  }
}
