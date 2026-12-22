import { HttpInterceptorFn } from '@angular/common/http';
import { LLAVE_TOKEN } from '../services/auth-service';

export const authInterceptor: HttpInterceptorFn = (req, next) => {
  const token = localStorage.getItem(LLAVE_TOKEN);
  if (!token) {
    return next(req);
  }
  const conToken = req.clone({
    setHeaders: {
      Authorization: `Bearer ${token}`,
    },
  });
  return next(conToken);
};
