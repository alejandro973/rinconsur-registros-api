package AccesoMicroservice.service;

import AccesoMicroservice.model.AccesoRegistro;
import AccesoMicroservice.repository.AccesoRegistroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccesoRegistroService {

    private final AccesoRegistroRepository repository;

    public AccesoRegistroService(AccesoRegistroRepository repository) {
        this.repository = repository;
    }

    public List<AccesoRegistro> listarTodos() {
        return repository.findAllByOrderByIdDesc();
    }

    public Optional<AccesoRegistro> obtenerPorId(Long id) {
        return repository.findById(id);
    }

    public AccesoRegistro crear(AccesoRegistro registro) {
        if (registro.getCantidadPersonas() == null || registro.getCantidadPersonas() <= 0) {
            throw new IllegalArgumentException("La cantidad de personas debe ser mayor a cero");
        }
        registro.setId(null);
        if (registro.getObservaciones() != null) {
            registro.setObservaciones(registro.getObservaciones().trim());
        }
        return repository.save(registro);
    }

    public Optional<AccesoRegistro> actualizar(Long id, AccesoRegistro datosActualizados) {
        if (datosActualizados.getCantidadPersonas() == null || datosActualizados.getCantidadPersonas() <= 0) {
            throw new IllegalArgumentException("La cantidad de personas debe ser mayor a cero");
        }
        return repository.findById(id).map(existente -> {
            existente.setNombreAcceso(datosActualizados.getNombreAcceso());
            existente.setTipoFlujo(datosActualizados.getTipoFlujo());
            existente.setMovimiento(datosActualizados.getMovimiento());
            existente.setRangoEtario(datosActualizados.getRangoEtario());
            existente.setCantidadPersonas(datosActualizados.getCantidadPersonas());
            existente.setObservaciones(
                datosActualizados.getObservaciones() != null
                    ? datosActualizados.getObservaciones().trim()
                    : null
            );
            return repository.save(existente);
        });
    }

    public boolean eliminar(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }
}