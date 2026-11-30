
package AccesoMicroservice.controller;

import AccesoMicroservice.model.AccesoRegistro;
import AccesoMicroservice.service.AccesoRegistroService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AccesoRegistroController.class)
class AccesoRegistroControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AccesoRegistroService service;

    @Test
    void listarTodosDebeResponderCorrectamente() throws Exception {
        when(service.listarTodos()).thenReturn(List.of(new AccesoRegistro()));

        mockMvc.perform(get("/api/registros"))
                .andExpect(status().isOk());

        verify(service).listarTodos();
    }

    @Test
    void obtenerPorIdDebeResponder200() throws Exception {
        AccesoRegistro registro = new AccesoRegistro();
        registro.setId(1L);

        when(service.obtenerPorId(1L)).thenReturn(Optional.of(registro));

        mockMvc.perform(get("/api/registros/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void obtenerPorIdDebeResponder404() throws Exception {
        when(service.obtenerPorId(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/registros/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void crearDebeResponder201() throws Exception {
        AccesoRegistro registro = new AccesoRegistro();
        registro.setId(1L);
        registro.setCantidadPersonas(5);

        when(service.crear(any(AccesoRegistro.class))).thenReturn(registro);

        mockMvc.perform(post("/api/registros")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "nombreAcceso": "Acceso principal",
                        "tipoFlujo": "Ingreso",
                        "movimiento": "Peatonal",
                        "rangoEtario": "Adulto",
                        "cantidadPersonas": 5
                    }
                    """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void crearDebeResponder400CuandoLaCantidadEsInvalida() throws Exception {
        when(service.crear(any(AccesoRegistro.class)))
                .thenThrow(new IllegalArgumentException(
                        "La cantidad de personas debe ser mayor a cero"));

        mockMvc.perform(post("/api/registros")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "nombreAcceso": "Acceso principal",
                        "tipoFlujo": "Ingreso",
                        "movimiento": "Peatonal",
                        "rangoEtario": "Adulto",
                        "cantidadPersonas": 0
                    }
                    """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void actualizarDebeResponder200() throws Exception {
        AccesoRegistro registro = new AccesoRegistro();
        registro.setId(1L);
        registro.setCantidadPersonas(8);

        when(service.actualizar(eq(1L), any(AccesoRegistro.class)))
                .thenReturn(Optional.of(registro));

        mockMvc.perform(put("/api/registros/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "nombreAcceso": "Acceso principal",
                        "tipoFlujo": "Ingreso",
                        "movimiento": "Peatonal",
                        "rangoEtario": "Adulto",
                        "cantidadPersonas": 8
                    }
                    """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.cantidadPersonas").value(8));
    }

    @Test
    void actualizarDebeResponder404CuandoNoExiste() throws Exception {
        when(service.actualizar(eq(99L), any(AccesoRegistro.class)))
                .thenReturn(Optional.empty());

        mockMvc.perform(put("/api/registros/99")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "nombreAcceso": "Acceso principal",
                        "tipoFlujo": "Ingreso",
                        "movimiento": "Peatonal",
                        "rangoEtario": "Adulto",
                        "cantidadPersonas": 8
                    }
                    """))
                .andExpect(status().isNotFound());
    }

    @Test
    void eliminarDebeResponder204() throws Exception {
        when(service.eliminar(1L)).thenReturn(true);

        mockMvc.perform(delete("/api/registros/1"))
                .andExpect(status().isNoContent());

        verify(service).eliminar(1L);
    }

    @Test
    void eliminarDebeResponder404CuandoNoExiste() throws Exception {
        when(service.eliminar(99L)).thenReturn(false);

        mockMvc.perform(delete("/api/registros/99"))
                .andExpect(status().isNotFound());
    }
}
