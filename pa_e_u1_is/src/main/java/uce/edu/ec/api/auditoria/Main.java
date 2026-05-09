package uce.edu.ec.api.auditoria;

import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String... args) {
        
    }

    public static class App implements QuarkusApplication{
        @Inject
        private RegistrarAuditoriaService registro;

        @Override
        public int run(String... args){
            Usuario u1 = new Usuario(24, 01, "Ivonne");
            Evento evento = new Evento("C", "N");
            this.registro.registrar(u1, evento);


            return 0;
        }
    }

}
