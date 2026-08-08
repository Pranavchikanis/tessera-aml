import { HttpErrorResponse, HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { catchError, throwError } from 'rxjs';
import { AuthService } from '../services/auth.service';

export const jwtInterceptor: HttpInterceptorFn = (req, next) => {
  const authService = inject(AuthService);
  const token = authService.getToken();

  if (token) {
    req = req.clone({
      setHeaders: {
        Authorization: `Bearer ${token}`
      }
    });
  }

  return next(req).pipe(
    catchError((error: HttpErrorResponse) => {
      if (error.status === 429) {
        // Find a way to show toast, or just alert for now since we don't have a global toast service injected easily here without circular deps
        alert('Rate limit exceeded. Please wait a moment before trying again.');
      } else if (error.status === 401) {
        authService.logout();
      }
      return throwError(() => error);
    })
  );
};
