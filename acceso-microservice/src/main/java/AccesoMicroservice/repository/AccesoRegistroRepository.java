package AccesoMicroservice.repository;

import AccesoMicroservice.model.AccesoRegistro;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AccesoRegistroRepository extends JpaRepository<AccesoRegistro, Long> {
    List<AccesoRegistro> findAllByOrderByIdDesc();
}