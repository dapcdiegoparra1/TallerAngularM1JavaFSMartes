import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Service, computed, inject, signal } from '@angular/core';
import { Observable, switchMap, tap } from 'rxjs';
import { Usuario } from '../models/usuario';

export const LLAVE_TOKEN = 'huella_token';

@Service()
export class AuthService {
    private readonly http = inject(HttpClient);
    private readonly usuarioPrivado = signal<Usuario | null>(null);

    readonly usuario = this.usuarioPrivado.asReadonly();
    readonly estaAutenticado = computed(() => this.usuarioPrivado() !== null);

    constructor() {
        const token = localStorage.getItem(LLAVE_TOKEN);
        if (token) {
            this.cargarUsuario(token).subscribe({
                error: () => this.salir(),
            });
        }
    }

    ingresar(correo: string, contrasena: string): Observable<Usuario> {
        return this.http
            .post<{ token: string }>('/api/auth/login', { correo, contrasena })
            .pipe(
                switchMap(({ token }) => {
                    localStorage.setItem(LLAVE_TOKEN, token);
                    return this.cargarUsuario(token);
                }),
            );
    }

    salir(): void {
        localStorage.removeItem(LLAVE_TOKEN);
        this.usuarioPrivado.set(null);
    }

    obtenerToken(): string | null {
        return localStorage.getItem(LLAVE_TOKEN);
    }

    private cargarUsuario(token: string): Observable<Usuario> {
        const headers = new HttpHeaders({ Authorization: `Bearer ${token}` });
        return this.http.get<Usuario>('/api/auth/yo', { headers }).pipe(
            tap((usuario) => this.usuarioPrivado.set(usuario)),
        );
    }
}