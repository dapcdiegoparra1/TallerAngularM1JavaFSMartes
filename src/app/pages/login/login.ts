import { HttpErrorResponse } from '@angular/common/http';
import { Component, inject, signal } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { AuthService } from '../../services/auth-service';
import { mensajeDeError } from '../../shared/mensaje-error';

@Component({
  selector: 'app-login',
  imports: [],
  templateUrl: './login.html',
  styleUrl: './login.css',
})
export class Login {
  private readonly auth = inject(AuthService);
  private readonly router = inject(Router);
  private readonly route = inject(ActivatedRoute);

  readonly correo = signal('');
  readonly contrasena = signal('');
  readonly error = signal<string | null>(null);

  actualizarCorreo(evento: Event): void {
    this.correo.set((evento.target as HTMLInputElement).value);
  }

  actualizarContrasena(evento: Event): void {
    this.contrasena.set((evento.target as HTMLInputElement).value);
  }

  enviar(evento: Event): void {
    evento.preventDefault();
    this.error.set(null);

    this.auth.ingresar(this.correo().trim(), this.contrasena()).subscribe({
      next: () => {
        const destino = this.route.snapshot.queryParamMap.get('returnUrl') || '/mascotas';
        this.router.navigateByUrl(destino);
      },
      error: (err: HttpErrorResponse) => {
        this.error.set(this.extraerMensaje(err));
      },
    });
  }

  private extraerMensaje(err: HttpErrorResponse): string {
    const cuerpo = err.error as { mensaje?: string } | null;
    if (cuerpo && typeof cuerpo.mensaje === 'string' && cuerpo.mensaje.trim().length > 0) {
      return cuerpo.mensaje;
    }
    return mensajeDeError(err);
  }
}