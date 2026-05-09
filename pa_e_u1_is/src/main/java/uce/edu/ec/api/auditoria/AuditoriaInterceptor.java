package uce.edu.ec.api.auditoria;

import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
@Auditoria
@Interceptor
public class AuditoriaInterceptor {

    @AroundInvoke
    public Object auditar(InvocationContext context)throws Exception{
        Object[] args = context.getParameters();
         /*for(int i = 0; i>args.length, i++){
            if(args instanceof Usuario){
                Usuario usuario = (Usuario) usuario;
                System.out.println(usuario.getNombre());
            }
         }*/
        System.out.println("Auditando " + Usuario.class.getName() + Evento.class.getName() );
        Object resultado = context.proceed();
        return resultado;
    }

}
