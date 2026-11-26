package AccesoMicroservice.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "registros_remotos")
public class AccesoRegistro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombreAcceso;

    @Column(nullable = false)
    private String tipoFlujo;

    @Column(nullable = false)
    private String movimiento;

    @Column(nullable = false)
    private String rangoEtario;

    @Column(nullable = false)
    private Integer cantidadPersonas;

    private String observaciones;

    private LocalDateTime fechaCreacion = LocalDateTime.now();

    public AccesoRegistro() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombreAcceso() { return nombreAcceso; }
    public void setNombreAcceso(String nombreAcceso) { this.nombreAcceso = nombreAcceso; }

    public String getTipoFlujo() { return tipoFlujo; }
    public void setTipoFlujo(String tipoFlujo) { this.tipoFlujo = tipoFlujo; }

    public String getMovimiento() { return movimiento; }
    public void setMovimiento(String movimiento) { this.movimiento = movimiento; }

    public String getRangoEtario() { return rangoEtario; }
    public void setRangoEtario(String rangoEtario) { this.rangoEtario = rangoEtario; }

    public Integer getCantidadPersonas() { return cantidadPersonas; }
    public void setCantidadPersonas(Integer cantidadPersonas) { this.cantidadPersonas = cantidadPersonas; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }
}