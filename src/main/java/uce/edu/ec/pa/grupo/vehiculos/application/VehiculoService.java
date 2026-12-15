package uce.edu.ec.pa.grupo.vehiculos.application;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.pa.grupo.vehiculos.domain.model.Vehiculo;
import uce.edu.ec.pa.grupo.vehiculos.domain.repository.VehiculoRepository;
import uce.edu.ec.pa.grupo.vehiculos.infraestructure.interceptor.Auditar;

@ApplicationScoped
@Transactional
public class VehiculoService {

    @Inject
    VehiculoRepository vehiculoRepository;

    @Auditar
    public Vehiculo consultar(Integer id){
       return this.vehiculoRepository.consultar(id);
    }
    @Auditar
    public void insertar(Vehiculo vehiculo){
        this.vehiculoRepository.insertar(vehiculo);
    }
    @Auditar
    public void eliminar(Integer id){
        this.vehiculoRepository.eliminar(id);
    }
    @Auditar
    public void actualizar(Vehiculo vehiculo){
        this.vehiculoRepository.actualizar(vehiculo);
    }
    @Auditar
    public Vehiculo buscarPorPlaca(String placa){
       return this.vehiculoRepository.buscarPorPlaca(placa);
    }
    @Auditar
    public List<Vehiculo> buscarPorPrecio(Double precio){
        return this.vehiculoRepository.buscarPorPrecio(precio);
    }
    @Auditar
    public List<Vehiculo> buscarPorFiltros(String marca, String modelo, Integer anioFabricacion, Double precioMaximo){
        return this.vehiculoRepository.buscarPorFiltros(marca, modelo, anioFabricacion, precioMaximo);
    }
}
