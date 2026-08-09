import { Component, ElementRef, OnInit, ViewChild, AfterViewInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, RouterModule } from '@angular/router';
import { Network, Options, Data } from 'vis-network';

@Component({
  selector: 'app-graph-workspace',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './graph-workspace.component.html',
  styleUrls: ['./graph-workspace.component.css']
})
export class GraphWorkspaceComponent implements OnInit, AfterViewInit {
  @ViewChild('networkCanvas') networkCanvas!: ElementRef;
  private networkInstance: Network | null = null;
  
  accountId: number = 1;
  depth: number = 2;
  minAmount: number = 0;
  
  nodes: any[] = [];
  edges: any[] = [];
  filteredEdges: any[] = [];
  
  selectedEdge: any = null;
  activeCases: any[] = [];
  
  constructor(private http: HttpClient, private route: ActivatedRoute) {}

  ngOnInit(): void {
    this.route.queryParams.subscribe(params => {
      if (params['id']) {
        this.accountId = +params['id'];
        this.loadGraph();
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

  ngAfterViewInit(): void {
    if (this.nodes.length > 0) {
      this.drawGraph();
    }
  }

  loadGraph() {
    this.http.get<any>(`/api/v1/network/traverse?id=${this.accountId}&depth=${this.depth}`)
      .subscribe({
        next: (data) => {
          this.nodes = data.nodes.map((n: any) => ({
            id: n.id,
            label: n.label,
            group: n.group,
            title: n.title,
            shape: n.group === 'PERSON' ? 'ellipse' : 'box',
            color: n.group === 'ACCOUNT' ? '#4ADE80' : '#38BDF8'
          }));
          this.edges = data.edges;
          this.applyFilters();
        },
        error: (err) => {
          if (err.status === 429) {
            alert('Rate limit exceeded. Please wait a moment before trying again.');
          } else {
            console.error('Failed to load graph', err);
          }
        }
      });
  }
  
  applyFilters() {
    this.filteredEdges = this.edges.filter(e => !e.value || e.value >= this.minAmount);
    this.drawGraph();
  }

  drawGraph() {
    if (!this.networkCanvas) return;
    
    const data: Data = {
      nodes: this.nodes,
      edges: this.filteredEdges.map(e => ({
        ...e,
        width: e.value && e.value >= 50000 ? 3 : 1,
        color: { color: e.color }
      }))
    };
    const options: Options = {
      nodes: {
        font: { color: '#ffffff' }
      },
      edges: {
        arrows: 'to',
        font: { color: '#ffffff', align: 'top' },
        smooth: { enabled: true, type: 'continuous', roundness: 0.5 }
      },
      physics: {
        barnesHut: { gravitationalConstant: -3000, springConstant: 0.04 }
      }
    };
    
    this.networkInstance = new Network(this.networkCanvas.nativeElement, data, options);
    
    this.networkInstance.on('selectEdge', (params) => {
       if (params.edges.length > 0) {
         const edgeId = params.edges[0];
         this.selectedEdge = this.filteredEdges.find(e => e.id === edgeId);
       }
    });
    
    this.networkInstance.on('deselectEdge', () => {
       this.selectedEdge = null;
    });
  }
  
  takeSnapshotAndAttach(caseId: number) {
    if (!caseId || !this.networkCanvas) return;
    
    const canvas = this.networkCanvas.nativeElement.querySelector('canvas');
    if (!canvas) {
        alert("Canvas not ready");
        return;
    }
    
    const dataUrl = canvas.toDataURL('image/png');
    
    this.http.post(`/api/v1/cases/${caseId}/evidence`, {
      description: `Graph Snapshot (Account ID: ${this.accountId}, Depth: ${this.depth})`,
      fileUrl: dataUrl
    }).subscribe({
      next: () => alert('Snapshot successfully attached to case!'),
      error: (err) => alert('Failed to attach snapshot')
    });
  }
}
