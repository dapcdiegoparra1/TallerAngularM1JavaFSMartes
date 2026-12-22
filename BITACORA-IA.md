# 🤖 Bitácora de IA · Huella Amiga

Una entrada por fase. Sé honesto: usar IA está permitido; lo que se evalúa es tu criterio para revisar lo que te da.

---

## Fase 1 · Base y componentes

**1. Qué le pedí a la IA (el prompt):**
Apoyo paso a paso para implementar la Fase 1 de Huella Amiga (modelo `Mascota`, mock `MASCOTAS`, componentes `Etiqueta`, `Encabezado`, `TarjetaMascota` con regla de edad y `ListadoMascotas`) siguiendo el contrato exacto y las convenciones de Angular 22.

**2. Qué me propuso (resumen, sin pegar todo):**
Definir la interfaz `Mascota` con el tipo cerrado `'perro' | 'gato'`, un arreglo inicial de 6 mascotas, componentes standalone usando `input.required()`, flujo de control moderno (`@for` con `track`, `@empty` y `@if`), método de formateo de edad con `Math.floor` y conexión en `App`.

**3. Qué detecté** (señales de Angular viejo, errores o cosas que no entendía):
Verifiqué que no se usaran `*ngFor`, `*ngIf`, `@Input()` ni `NgModule`, que todos los `data-testid` y selectores coincidieran exactamente con el contrato, y que `src/app/services/.gitkeep` existiera para que Git registre la carpeta vacía.

**4. Qué cambié y cómo lo verifiqué** (documentación, pruebas, navegador):
Se ejecutó el calificador automático `npm run calificar -- 1` y la compilación del proyecto para confirmar que pasan las 35 pruebas de comportamiento y estructura de la Fase 1.

---
## Fase 2 · Navegación

**1. Qué le pedí a la IA (el prompt):**
Guía paso a paso para implementar el enrutamiento de la Fase 2 (Inicio, DetalleMascota, NoEncontrada, lazy loading con loadComponent, withComponentInputBinding() y navegación en Encabezado y TarjetaMascota).

**2. Qué me propuso (resumen, sin pegar todo):**
Configurar las 4 rutas sin RouterModule, usar loadComponent para listado y detalle, habilitar withComponentInputBinding(), leer id como input.required<string>() con Number(this.id()) en un computed(), y usar routerLink/routerLinkActive.

**3. Qué detecté** (señales de Angular viejo, errores o cosas que no entendía):
Verifiqué que no quedaran imports estáticos de ListadoMascotas ni DetalleMascota en app.routes.ts, que ** fuera la última ruta y que ningún enlace interno usara href="/...".

**4. Qué cambié y cómo lo verifiqué** (documentación, pruebas, navegador):
Apliqué los cambios manualmente y validé con npm run calificar -- 2 y npm run calificar -- 1 (y en ng serve probando /, /mascotas, /mascotas/1, /mascotas/999 y una ruta 404).

---
## Fase 3 · Estado compartido

**1. Qué le pedí a la IA (el prompt):**
Guía paso a paso para separar el estado local del listado (buscador y casilla con signal/computed) del estado compartido de favoritas (FavoritosStore con @Service(), asReadonly(), output() en la tarjeta, contador en Encabezado y página MiLista).

**2. Qué me propuso (resumen, sin pegar todo):**
Crear FavoritosStore con @Service(), mantener el arreglo privado y exponer ids con asReadonly() y total con computed(), emitir el id desde TarjetaMascota con output<number>() sin inyectar el servicio, y cargar mi-lista con loadComponent antes de **.

**3. Qué detecté** (señales de Angular viejo, errores o cosas que no entendía):
Verifiqué que no se usaran @Injectable, @Output, EventEmitter, BehaviorSubject ni effect(), y que el mock incluyera a Nube adoptada para el escenario de filtros combinados.

**4. Qué cambié y cómo lo verifiqué** (documentación, pruebas, navegador):
Apliqué los cambios manualmente y validé con npm run calificar -- 3 (y las fases 1 y 2) para confirmar que todas las pruebas pasan sin regresiones.

---
## Fase 4 · API real, refactor y entrega

**1. Qué le pedí a la IA (el prompt):**
Guía paso a paso para conectar el portal a la API real con MascotasApi (@Service() e inject(HttpClient)), crear SolicitudAdopcion y mensajeDeError, agregar estados cargando/error y el formulario de solicitud en el detalle, y retirar el uso de mascotas.mock de todas las vistas.

**2. Qué me propuso (resumen, sin pegar todo):**
Centralizar las llamadas HTTP en MascotasApi usando rutas relativas /api/..., traducir códigos 0, 404, >=500 y otros en mensajeDeError, manejar carga/error con signals en ListadoMascotas y DetalleMascota, validar campos con computed() para deshabilitar el botón, y conectar Inicio y MiLista al mismo servicio.

**3. Qué detecté** (señales de Angular viejo, errores o cosas que no entendía):
Verifiqué que no se usara HttpClientModule, constructor(private http: HttpClient), @Injectable ni effect(), que ningún componente o página importara HttpClient ni mascotas.mock, y que un 404 en detalle mostrara "Mascota no encontrada" en lugar de error de servidor.

**4. Qué cambié y cómo lo verifiqué** (documentación, pruebas, navegador):
Apliqué los cambios manualmente y validé con npm run calificar -- M1 para comprobar las 124 pruebas del Módulo 1 (Fases 1 a 4), además de probar con el backend local (api-modulo1.jar) y ng serve.

---
## Fase 5 · Tu propio backend y retirar una solicitud

**1. Qué le pedí a la IA (el prompt):**
Guía paso a paso para implementar el backend propio en Spring Boot (MascotaController, SolicitudService, SolicitudController, @RestControllerAdvice y SeguridadConfig inicial) y la funcionalidad de listar y retirar solicitudes en Angular (SolicitudesApi y MisSolicitudes).

**2. Qué me propuso (resumen, sin pegar todo):**
Separar el backend en paquetes seguridad, error, mascota y solicitud, usar AtomicInteger para los códigos HUE-, centralizar errores en un @RestControllerAdvice, responder 204 en DELETE, y en Angular eliminar la fila solo dentro del next del subscribe mostrando el mensaje del servidor si falla.

**3. Qué detecté** (señales de Angular viejo, errores o cosas que no entendía):
Confirmé que pom.xml ya trae Spring Security (por lo que se necesita el SecurityFilterChain base para no bloquear las rutas en Fase 5), que el código no dependa de lista.size() y que MisSolicitudes no importe HttpClient.

**4. Qué cambié y cómo lo verifiqué** (documentación, pruebas, navegador):
Creé los archivos en backend/api-huella/src/main/ y src/app/, y validé con npm run calificar -- 5 (pruebas JUnit del backend y Vitest de Angular).

---
## Fase 6 · Los adoptantes ingresan (login con JWT)

**1. Qué le pedí a la IA (el prompt):**
Guía paso a paso para implementar el login con BCrypt y JWT en Spring Boot (SeguridadConfig, TokenService, AuthController, NoAutorizadoException) y el manejo de sesión en Angular (AuthService, página Login y saludo/salida en Encabezado).

**2. Qué me propuso (resumen, sin pegar todo):**
Configurar BCryptPasswordEncoder, JwtEncoder y JwtDecoder (HS256), validar contraseñas con matches sin escribir claves en texto plano, responder el mismo 401 ante correo o contraseña incorrectos, validar el JWT con JwtDecoder en /api/auth/yo sin exponer la contraseña, y centralizar huella_token y el estado de sesión en AuthService usando signals.

**3. Qué detecté** (señales de Angular viejo, errores o cosas que no entendía):
Verifiqué que ninguna página ni componente toque localStorage, que /api/auth/yo use un record propio (UsuarioRespuesta) sin el campo de contraseña, y que las contraseñas nunca aparezcan en el código fuente del backend.

**4. Qué cambié y cómo lo verifiqué** (documentación, pruebas, navegador):
Apliqué los cambios en el backend y frontend y validé con npm run calificar -- 6 y npm run calificar -- 5 para confirmar que ambas fases quedan en verde.

---

## Fase 7 · Cada adoptante, sus solicitudes

**1. Qué le pedí a la IA (el prompt):**
Implementar los cambios completos de la Fase 7: proteger `/api/solicitudes/**` con JWT y propiedad por usuario en Spring Boot, y crear los interceptores funcionales (`authInterceptor`, `erroresInterceptor`), el guard `autenticadoGuard` y el regreso con `returnUrl` en Angular.

**2. Qué me propuso (resumen, sin pegar todo):**
Configurar `.requestMatchers("/api/solicitudes/**").authenticated()` + `.oauth2ResourceServer(jwt)` en `SeguridadConfig`, identificar al dueño con `@AuthenticationPrincipal Jwt` y responder `403` mediante `AccesoDenegadoException` en `@RestControllerAdvice`; en Angular, crear interceptores y guard funcionales (`HttpInterceptorFn`, `CanActivateFn`), usar `Injector` en `erroresInterceptor` para evitar ciclo NG0200, registrar ambos en `app.config.ts`, proteger `mis-solicitudes` con `UrlTree` y leer `returnUrl` en `Login`.

**3. Qué detecté** (señales de Angular viejo, errores o cosas que no entendía):
Verifiqué que no se usaran clases (`implements HttpInterceptor` / `CanActivate`), que el token no se enviara por URL ni se imprimiera en consola, que el dueño saliera siempre del `sub` del JWT (nunca del cuerpo del formulario), y que el orden de las reglas en `SecurityFilterChain` pusiera `/api/solicitudes/**` antes de `anyRequest().permitAll()`.

**4. Qué cambié y cómo lo verifiqué** (documentación, pruebas, navegador):
Se revisaron todos los archivos modificados en backend y frontend y se validó manualmente con `npm run calificar -- 7`, `npm run calificar -- 6` y `npm run calificar -- 5`.
