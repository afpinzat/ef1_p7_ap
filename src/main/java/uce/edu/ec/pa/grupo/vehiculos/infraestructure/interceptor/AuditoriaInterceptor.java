package uce.edu.ec.pa.grupo.vehiculos.infraestructure.interceptor;

import java.time.LocalDateTime;

import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import uce.edu.ec.pa.grupo.vehiculos.domain.model.Auditoria;
import uce.edu.ec.pa.grupo.vehiculos.domain.repository.AuditoriaRepository;


@Interceptor
@Auditar
public class AuditoriaInterceptor {

    @Inject
    AuditoriaRepository auditoriaRepository;

    @AroundInvoke
     public Object auditar(InvocationContext context) throws Exception {
        String nombreMetodo = context.getMethod().getName();
        long tiempoInicio = System.currentTimeMillis();
        Object resultado = context.proceed();
        long tiempoFin = System.currentTimeMillis();

        Auditoria auditoria = new Auditoria();
        auditoria.setNombreMetodo(nombreMetodo);
        auditoria.setFechaEjecucion(LocalDateTime.now());
        auditoria.setDuracionEjecucion((int) (tiempoFin - tiempoInicio));
        this.auditoriaRepository.insertar(auditoria);
        return resultado;
    }
}
