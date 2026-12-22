import { HttpClient } from '@angular/common/http';
import { Service, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { SolicitudRegistrada } from '../models/solicitud-registrada';

@Service()
export class SolicitudesApi {
    private readonly http = inject(HttpClient);

    listar(): Observable<SolicitudRegistrada[]> {
        return this.http.get<SolicitudRegistrada[]>('/api/solicitudes');
    }

    retirar(codigo: string): Observable<void> {
        return this.http.delete<void>(`/api/solicitudes/${codigo}`);
    }
}