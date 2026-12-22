package co.huellaamiga.api.solicitud;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/solicitudes")
public class SolicitudController {

    private final SolicitudService service;

    public SolicitudController(SolicitudService service) {
        this.service = service;
    }

    @GetMapping
    public List<SolicitudRegistrada> listar(@AuthenticationPrincipal Jwt token) {
        return service.listar(token.getSubject());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SolicitudRegistrada registrar(
            @RequestBody SolicitudAdopcion solicitud,
            @AuthenticationPrincipal Jwt token) {
        return service.registrar(solicitud, token.getSubject());
    }

    @DeleteMapping("/{codigo}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void retirar(@PathVariable String codigo, @AuthenticationPrincipal Jwt token) {
        service.retirar(codigo, token.getSubject());
    }
}