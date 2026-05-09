package uce.edu.ec.api.auditoria;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class AuditoriaSMS implements TipoAuditoria{

    @Override
    public void notificar(Usuario usuario, Evento evento) {
        System.out.println("Notificacion por SMS");
    }

}
