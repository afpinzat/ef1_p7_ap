package uce.edu.ec.pa.grupo.vehiculos.infraestructure.persistence.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import uce.edu.ec.pa.grupo.vehiculos.domain.model.Auditoria;
import uce.edu.ec.pa.grupo.vehiculos.domain.repository.AuditoriaRepository;

@ApplicationScoped
@Transactional
public class AuditoriaRepositoryImpl implements AuditoriaRepository{

    @Inject
    EntityManager entityManager;

    @Override
    public void insertar(Auditoria auditoria) {
        // TODO Auto-generated method stub
        this.entityManager.persist(auditoria);
    }

}
