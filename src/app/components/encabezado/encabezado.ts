import { Component, computed, inject } from '@angular/core';
import { RouterLink, RouterLinkActive } from '@angular/router';
import { AuthService } from '../../services/auth-service';
import { FavoritosStore } from '../../services/favoritos-store';

@Component({
  selector: 'app-encabezado',
  imports: [RouterLink, RouterLinkActive],
  templateUrl: './encabezado.html',
  styleUrl: './encabezado.css',
})
export class Encabezado {
  protected readonly favoritos = inject(FavoritosStore);
  protected readonly auth = inject(AuthService);

  protected readonly primerNombre = computed(
    () => this.auth.usuario()?.nombre.split(' ')[0] ?? '',
  );

  salir(): void {
    this.auth.salir();
  }
}