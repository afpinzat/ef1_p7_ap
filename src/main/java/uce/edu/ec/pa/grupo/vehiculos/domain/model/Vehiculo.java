package uce.edu.ec.pa.grupo.vehiculos.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehiculo")
@NamedNativeQueries({
    @NamedNativeQuery(name="buscarPorPrecioSuperior", query = "SELECT * FROM vehiculos v WHERE v.vehi_precio > :precio", resultClass = Vehiculo.class)
})
public class Vehiculo {

    @Id
    @SequenceGenerator(name="vehiculo_seq", sequenceName = "vehiculo_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE ,generator = "vehiculo_seq")
    @Column(name="vehi_id")
    private Integer id;
    @Column(name="vehi_placa")
    private String placa;
    @Column(name="vehi_precio")
    private Double precio;
    @Column(name="vehi_anio_fabricacion")
    private Integer anioFabricacion;
    @Column(name="vehi_fecha_registro")
    private LocalDateTime fechaRegistro;
    @Column(name="vehi_modelo")
    private String modelo;
   
    
    public Vehiculo() {
    }

    public Vehiculo(Integer id, String placa, String modelo, Double precio, Integer anioFabricacion, LocalDateTime fechaRegistro) {
        this.id = id;
        this.placa = placa;
        this.precio = precio;
        this.anioFabricacion = anioFabricacion;
        this.fechaRegistro = fechaRegistro;
        this.modelo = modelo;
    }

    

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Integer getAnioFabricacion() {
        return anioFabricacion;
    }

    public void setAnioFabricacion(Integer anioFabricacion) {
        this.anioFabricacion = anioFabricacion;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    @Override
    public String toString() {
        return "Vehiculo [id=" + id + ", placa=" + placa + ", precio=" + precio + ", anioFabricacion=" + anioFabricacion
                + ", fechaRegistro=" + fechaRegistro + "]";
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    

    
}
