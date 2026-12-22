import { Routes } from '@angular/router';
import { autenticadoGuard } from './guards/autenticado-guard';
import { Inicio } from './pages/inicio/inicio';
import { NoEncontrada } from './pages/no-encontrada/no-encontrada';

export const routes: Routes = [
    { path: '', component: Inicio, title: 'Huella Amiga · Inicio' },
    {
        path: 'mascotas',
        loadComponent: () =>
            import('./pages/listado-mascotas/listado-mascotas').then((m) => m.ListadoMascotas),
        title: 'Huella Amiga · Mascotas',
    },
    {
        path: 'mascotas/:id',
        loadComponent: () =>
            import('./pages/detalle-mascota/detalle-mascota').then((m) => m.DetalleMascota),
        title: 'Huella Amiga · Detalle',
    },
    {
        path: 'mi-lista',
        loadComponent: () => import('./pages/mi-lista/mi-lista').then((m) => m.MiLista),
        title: 'Huella Amiga · Mi lista',
    },
    {
        path: 'mis-solicitudes',
        canActivate: [autenticadoGuard],
        loadComponent: () =>
            import('./pages/mis-solicitudes/mis-solicitudes').then((m) => m.MisSolicitudes),
        title: 'Huella Amiga · Mis solicitudes',
    },
    {
        path: 'login',
        loadComponent: () => import('./pages/login/login').then((m) => m.Login),
        title: 'Huella Amiga · Ingresar',
    },
    { path: '**', component: NoEncontrada, title: 'Huella Amiga · Página no encontrada' },
];