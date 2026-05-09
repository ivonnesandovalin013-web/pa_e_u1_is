package uce.edu.ec.api.auditoria;
public interface TipoAuditoria {
    void notificar(Usuario usuario, Evento evento);

}
