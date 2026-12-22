package co.huellaamiga.api.solicitud;

import co.huellaamiga.api.error.DatosInvalidosException;
import co.huellaamiga.api.error.NoEncontradoException;
import co.huellaamiga.api.mascota.Mascota;
import co.huellaamiga.api.mascota.MascotaRepositorio;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.stereotype.Service;

@Service
public class SolicitudService {

    private final MascotaRepositorio mascotaRepositorio;
    private final List<SolicitudRegistrada> solicitudes = new CopyOnWriteArrayList<>();
    private final AtomicInteger secuencia = new AtomicInteger(1000);

    public SolicitudService(MascotaRepositorio mascotaRepositorio) {
        this.mascotaRepositorio = mascotaRepositorio;
    }

    public List<SolicitudRegistrada> listar() {
        return List.copyOf(solicitudes);
    }

    public SolicitudRegistrada registrar(SolicitudAdopcion solicitud) {
        if (solicitud == null
                || solicitud.mascotaId() == null
                || estaVacio(solicitud.nombreCompleto())
                || estaVacio(solicitud.correo())
                || estaVacio(solicitud.motivo())) {
            throw new DatosInvalidosException("Faltan datos de la solicitud.");
        }

        String correo = solicitud.correo().trim();
        if (!esCorreoValido(correo)) {
            throw new DatosInvalidosException("El correo no es válido.");
        }

        Mascota mascota = mascotaRepositorio.buscar(solicitud.mascotaId())
                .orElseThrow(() -> new NoEncontradoException("Esa mascota no existe."));

        String codigo = "HUE-" + secuencia.incrementAndGet();
        SolicitudRegistrada registrada = new SolicitudRegistrada(
                codigo,
                mascota.id(),
                mascota.nombre(),
                solicitud.nombreCompleto().trim(),
                correo,
                solicitud.motivo().trim());
        solicitudes.add(registrada);
        return registrada;
    }

    public void retirar(String codigo) {
        boolean eliminada = solicitudes.removeIf(s -> s.codigo().equals(codigo));
        if (!eliminada) {
            throw new NoEncontradoException("Esa solicitud no existe.");
        }
    }

    private boolean estaVacio(String texto) {
        return texto == null || texto.isBlank();
    }

    private boolean esCorreoValido(String correo) {
        int arroba = correo.indexOf('@');
        if (arroba <= 0 || arroba != correo.lastIndexOf('@')) {
            return false;
        }
        String dominio = correo.substring(arroba + 1);
        int punto = dominio.indexOf('.');
        return punto > 0 && punto < dominio.length() - 1;
    }
}
