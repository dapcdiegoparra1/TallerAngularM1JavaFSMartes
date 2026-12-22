import { HttpErrorResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { SolicitudRegistrada } from '../../models/solicitud-registrada';
import { SolicitudesApi } from '../../services/solicitudes-api';
import { mensajeDeError } from '../../shared/mensaje-error';

@Component({
  selector: 'app-mis-solicitudes',
  imports: [],
  templateUrl: './mis-solicitudes.html',
  styleUrl: './mis-solicitudes.css',
})
export class MisSolicitudes implements OnInit {
  private readonly api = inject(SolicitudesApi);

  readonly solicitudes = signal<SolicitudRegistrada[]>([]);
  readonly cargando = signal(true);
  readonly error = signal<string | null>(null);

  ngOnInit(): void {
    this.api.listar().subscribe({
      next: (datos) => {
        this.solicitudes.set(datos);
        this.cargando.set(false);
      },
      error: (err: HttpErrorResponse) => {
        this.error.set(this.extraerMensaje(err));
        this.cargando.set(false);
      },
    });
  }

  retirar(codigo: string): void {
    this.error.set(null);
    this.api.retirar(codigo).subscribe({
      next: () => {
        this.solicitudes.update((lista) => lista.filter((s) => s.codigo !== codigo));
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