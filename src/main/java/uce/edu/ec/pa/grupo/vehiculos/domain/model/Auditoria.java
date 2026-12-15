package uce.edu.ec.pa.grupo.vehiculos.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "auditorias")
public class Auditoria {

    @Id
    @SequenceGenerator(name="auditoria_seq", sequenceName = "auditoria_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE ,generator = "auditoria_seq")
    @Column(name="audi_id")
    private Integer Id;
    @Column(name="audi_nombreMetodo")
    private String nombreMetodo;
    @Column(name="audi_fecha_ejecucion")
    private LocalDateTime fechaEjecucion;
    @Column(name="audi_duracion_ejecucion")
    private Integer duracionEjecucion;
   
   
    public Auditoria(Integer id, String nombreMetodo, LocalDateTime fechaEjecucion, Integer duracionEjecucion) {
        Id = id;
        this.nombreMetodo = nombreMetodo;
        this.fechaEjecucion = fechaEjecucion;
        this.duracionEjecucion = duracionEjecucion;
    }

    public Auditoria() {
    }

    public Integer getId() {
        return Id;
    }

    public void setId(Integer id) {
        Id = id;
    }

    public String getNombreMetodo() {
        return nombreMetodo;
    }

    public void setNombreMetodo(String nombreMetodo) {
        this.nombreMetodo = nombreMetodo;
    }

    public LocalDateTime getFechaEjecucion() {
        return fechaEjecucion;
    }

    public void setFechaEjecucion(LocalDateTime fechaEjecucion) {
        this.fechaEjecucion = fechaEjecucion;
    }

    public Integer getDuracionEjecucion() {
        return duracionEjecucion;
    }

    public void setDuracionEjecucion(Integer duracionEjecucion) {
        this.duracionEjecucion = duracionEjecucion;
    }        

    
}
