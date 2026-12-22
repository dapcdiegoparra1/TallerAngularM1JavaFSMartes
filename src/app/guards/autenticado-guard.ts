import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { LLAVE_TOKEN } from '../services/auth-service';

export const autenticadoGuard: CanActivateFn = (_route, state) => {
  if (localStorage.getItem(LLAVE_TOKEN)) {
    return true;
  }
  return inject(Router).createUrlTree(['/login'], {
    queryParams: { returnUrl: state.url },
  });
};
