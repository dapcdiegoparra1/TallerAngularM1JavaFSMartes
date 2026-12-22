package co.huellaamiga.api.mascota;

import co.huellaamiga.api.error.NoEncontradoException;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/mascotas")
public class MascotaController {

    private final MascotaRepositorio repositorio;

    public MascotaController(MascotaRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @GetMapping
    public List<Mascota> listar() {
        return repositorio.listar();
    }

    @GetMapping("/{id}")
    public Mascota obtener(@PathVariable int id) {
        return repositorio.buscar(id)
                .orElseThrow(() -> new NoEncontradoException("Esa mascota no existe."));
    }
}