package co.huellaamiga.api.auth;

import co.huellaamiga.api.error.NoAutorizadoException;
import co.huellaamiga.api.seguridad.TokenService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private static final String ERROR_CREDENCIALES = "Correo o contraseña incorrectos.";
    private static final String ERROR_SESION = "Tu sesión no es válida. Ingresa de nuevo.";

    private final UsuarioRepositorio usuarioRepositorio;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public AuthController(
            UsuarioRepositorio usuarioRepositorio,
            PasswordEncoder passwordEncoder,
            TokenService tokenService) {
        this.usuarioRepositorio = usuarioRepositorio;
        this.passwordEncoder = passwordEncoder;
        this.tokenService = tokenService;
    }

    @PostMapping("/login")
    public TokenRespuesta login(@RequestBody LoginPeticion peticion) {
        if (peticion == null || peticion.correo() == null || peticion.contrasena() == null) {
            throw new NoAutorizadoException(ERROR_CREDENCIALES);
        }

        Usuario usuario = usuarioRepositorio.buscarPorCorreo(peticion.correo().trim())
                .orElseThrow(() -> new NoAutorizadoException(ERROR_CREDENCIALES));

        if (!passwordEncoder.matches(peticion.contrasena(), usuario.contrasenaCifrada())) {
            throw new NoAutorizadoException(ERROR_CREDENCIALES);
        }

        return new TokenRespuesta(tokenService.generarToken(usuario));
    }

    @GetMapping("/yo")
    public UsuarioRespuesta yo(
            @RequestHeader(value = "Authorization", required = false) String autorizacion) {
        if (autorizacion == null || !autorizacion.startsWith("Bearer ")) {
            throw new NoAutorizadoException(ERROR_SESION);
        }

        String token = autorizacion.substring("Bearer ".length()).trim();
        if (token.isEmpty()) {
            throw new NoAutorizadoException(ERROR_SESION);
        }

        String correo = tokenService.extraerCorreo(token);
        Usuario usuario = usuarioRepositorio.buscarPorCorreo(correo)
                .orElseThrow(() -> new NoAutorizadoException(ERROR_SESION));

        return new UsuarioRespuesta(usuario.id(), usuario.nombre(), usuario.correo());
    }
}