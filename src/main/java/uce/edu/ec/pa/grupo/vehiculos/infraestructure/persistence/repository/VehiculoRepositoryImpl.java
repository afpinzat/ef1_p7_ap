package uce.edu.ec.pa.grupo.vehiculos.infraestructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;
import uce.edu.ec.pa.grupo.vehiculos.domain.model.Vehiculo;
import uce.edu.ec.pa.grupo.vehiculos.domain.repository.VehiculoRepository;

@ApplicationScoped
@Transactional
public class VehiculoRepositoryImpl implements VehiculoRepository {

    @Inject
    EntityManager entityManager;

    @Override
    public void actualizar(Vehiculo vehiculo) {
        // TODO Auto-generated method stub
        this.entityManager.merge(vehiculo);
    }

    @Override
    public List<Vehiculo> buscarPorFiltros(String marca, String modelo, Integer anioFabricacion, Double precioMaximo) {
        // TODO Auto-generated method stub
       CriteriaBuilder criteriaBuilder = this.entityManager.getCriteriaBuilder();
       CriteriaQuery<Vehiculo> criteriaQuery = criteriaBuilder.createQuery(Vehiculo.class);
       Root<Vehiculo> entidad = criteriaQuery.from(Vehiculo.class);
       
        List<Predicate> predicados = new ArrayList<>();

        if(marca!=null){
            Predicate condicioMarca = criteriaBuilder.equal(entidad.get("marca"), marca);
            predicados.add(condicioMarca);
        }

        if(modelo!=null){
            Predicate condicioModelo = criteriaBuilder.like(entidad.get("modelo"),"%"+ modelo+ "%");
             predicados.add(condicioModelo);
        }

        if(anioFabricacion!=null){
            Predicate condicionAnioFabricacion = criteriaBuilder.greaterThanOrEqualTo(entidad.get("anioFabricacion"), anioFabricacion);
             predicados.add(condicionAnioFabricacion);
        }

        if(precioMaximo!=null){
            Predicate condicionPrecioMaximo = criteriaBuilder.lessThanOrEqualTo(entidad.get("precio"), precioMaximo);
             predicados.add(condicionPrecioMaximo);
        }

        criteriaQuery.select(entidad).where(predicados);

        TypedQuery<Vehiculo> query = this.entityManager.createQuery(criteriaQuery);

        return query.getResultList();
    }

    @Override
    public Vehiculo buscarPorPlaca(String placa) {
        TypedQuery<Vehiculo> query = this.entityManager.createQuery("SELECT v FROM Vehiculo v WHERE v.placa = :placa",
                Vehiculo.class);
        query.setParameter("placa", placa);
        return query.getSingleResult();
    }

    @Override
    public List<Vehiculo> buscarPorPrecio(Double precio) {
        TypedQuery<Vehiculo> query = this.entityManager.createNamedQuery("Vehiculo.buscarPrecioSuperior",
                Vehiculo.class);
        query.setParameter("precio", precio);

        return query.getResultList();
    }

    @Override
    public Vehiculo consultar(Integer id) {
        // TODO Auto-generated method stub
        return this.entityManager.find(Vehiculo.class, id);
    }

    @Override
    public void eliminar(Integer id) {
        // TODO Auto-generated method stub
        Vehiculo vehiculo = this.consultar(id);
        this.entityManager.remove(vehiculo);
    }

    @Override
    public void insertar(Vehiculo vehiculo) {
        // TODO Auto-generated method stub
        this.entityManager.persist(vehiculo);
    }

}
