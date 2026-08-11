import { Routes } from '@angular/router';
import { LoginComponent } from './features/auth/login/login.component';
import { DashboardComponent } from './features/dashboard/dashboard/dashboard.component';
import { UploadComponent } from './features/ingestion/upload/upload.component';
import { QueueComponent } from './features/resolution/queue/queue.component';
import { GraphWorkspaceComponent } from './features/investigation/graph-workspace/graph-workspace.component';
import { TimelineWorkspaceComponent } from './features/investigation/timeline-workspace/timeline-workspace.component';

export const routes: Routes = [
    { path: 'login', component: LoginComponent },
    { path: 'dashboard', component: DashboardComponent },
    { path: 'ingestion', component: UploadComponent },
    { path: 'ingestion/errors', loadComponent: () => import('./features/ingestion/parsing-errors/parsing-errors.component').then(m => m.ParsingErrorsComponent) },
    { path: 'resolution', component: QueueComponent },
    { path: 'investigation/graph', component: GraphWorkspaceComponent },
    { path: 'investigation/timeline', component: TimelineWorkspaceComponent },
    { path: 'investigation/cases', loadComponent: () => import('./features/investigation/case-list/case-list.component').then(m => m.CaseListComponent) },
    { path: 'investigation/cases/:id', loadComponent: () => import('./features/investigation/case-dossier/case-dossier.component').then(m => m.CaseDossierComponent) },
    { path: 'audit', loadComponent: () => import('./features/audit/audit-log/audit-log.component').then(m => m.AuditLogComponent) },
    { path: 'admin/users', loadComponent: () => import('./features/admin/users/users.component').then(m => m.UsersComponent) },
    { path: 'admin/thresholds', loadComponent: () => import('./features/admin/thresholds/thresholds.component').then(m => m.ThresholdsComponent) },
    { path: '', redirectTo: '/login', pathMatch: 'full' },
    { path: '**', redirectTo: '/login' }
];
