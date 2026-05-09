package uce.edu.ec.api.auditoria;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
@Auditoria
@ApplicationScoped
public class RegistrarAuditoriaService {

    @Inject
    Instance<TipoAuditoria> tipo;
    
    public void registrar (Usuario usuario, Evento evento){
        for(TipoAuditoria tipos : tipo){
            tipos.notificar(usuario, evento);
        }

        System.out.println("Procesando Pedido");

    }
}
