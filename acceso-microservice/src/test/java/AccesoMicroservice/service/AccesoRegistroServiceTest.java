
package AccesoMicroservice.service;

import AccesoMicroservice.model.AccesoRegistro;
import AccesoMicroservice.repository.AccesoRegistroRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccesoRegistroServiceTest {

    @Mock
    private AccesoRegistroRepository repository;

    @InjectMocks
    private AccesoRegistroService service;

    @Test
    void listarTodosDebeDevolverRegistros() {
        when(repository.findAllByOrderByIdDesc())
                .thenReturn(List.of(new AccesoRegistro()));

        List<AccesoRegistro> resultado = service.listarTodos();

        assertEquals(1, resultado.size());
        verify(repository).findAllByOrderByIdDesc();
    }

    @Test
    void obtenerPorIdDebeEncontrarRegistro() {
        AccesoRegistro registro = new AccesoRegistro();

        when(repository.findById(1L))
                .thenReturn(Optional.of(registro));

        Optional<AccesoRegistro> resultado = service.obtenerPorId(1L);

        assertTrue(resultado.isPresent());
        verify(repository).findById(1L);
    }

    @Test
    void crearDebeGuardarRegistroCorrectamente() {
        AccesoRegistro registro = new AccesoRegistro();
        registro.setId(10L);
        registro.setCantidadPersonas(5);
        registro.setObservaciones("  Prueba de registro  ");

        when(repository.save(any(AccesoRegistro.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        AccesoRegistro resultado = service.crear(registro);

        assertNull(resultado.getId());
        assertEquals(5, resultado.getCantidadPersonas());
        assertEquals("Prueba de registro", resultado.getObservaciones());

        verify(repository).save(registro);
    }

    @Test
    void crearDebeRechazarCantidadCero() {
        AccesoRegistro registro = new AccesoRegistro();
        registro.setCantidadPersonas(0);

        assertThrows(IllegalArgumentException.class,
                () -> service.crear(registro));

        verify(repository, never()).save(any());
    }

    @Test
    void crearDebeRechazarCantidadNula() {
        AccesoRegistro registro = new AccesoRegistro();
        registro.setCantidadPersonas(null);

        assertThrows(IllegalArgumentException.class,
                () -> service.crear(registro));

        verify(repository, never()).save(any());
    }

    @Test
    void actualizarDebeModificarRegistroExistente() {
        AccesoRegistro existente = new AccesoRegistro();
        existente.setCantidadPersonas(3);

        AccesoRegistro nuevosDatos = new AccesoRegistro();
        nuevosDatos.setNombreAcceso("Acceso principal");
        nuevosDatos.setTipoFlujo("Ingreso");
        nuevosDatos.setMovimiento("Peatonal");
        nuevosDatos.setRangoEtario("Adulto");
        nuevosDatos.setCantidadPersonas(8);
        nuevosDatos.setObservaciones("  Registro actualizado  ");

        when(repository.findById(1L))
                .thenReturn(Optional.of(existente));

        when(repository.save(existente))
                .thenReturn(existente);

        Optional<AccesoRegistro> resultado =
                service.actualizar(1L, nuevosDatos);

        assertTrue(resultado.isPresent());
        assertEquals("Acceso principal", existente.getNombreAcceso());
        assertEquals(8, existente.getCantidadPersonas());
        assertEquals("Registro actualizado", existente.getObservaciones());

        verify(repository).save(existente);
    }

    @Test
    void actualizarDebeDevolverVacioSiNoExiste() {
        AccesoRegistro datos = new AccesoRegistro();
        datos.setCantidadPersonas(5);

        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        Optional<AccesoRegistro> resultado =
                service.actualizar(99L, datos);

        assertTrue(resultado.isEmpty());
        verify(repository, never()).save(any());
    }

    @Test
    void eliminarDebeEliminarRegistroExistente() {
        when(repository.existsById(1L)).thenReturn(true);

        boolean resultado = service.eliminar(1L);

        assertTrue(resultado);
        verify(repository).deleteById(1L);
    }

    @Test
    void eliminarDebeDevolverFalsoSiNoExiste() {
        when(repository.existsById(99L)).thenReturn(false);

        boolean resultado = service.eliminar(99L);

        assertFalse(resultado);
        verify(repository, never()).deleteById(anyLong());
    }
}
