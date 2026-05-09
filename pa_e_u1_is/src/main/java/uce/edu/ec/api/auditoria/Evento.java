package uce.edu.ec.api.auditoria;
public class Evento {
    private String C;
    private String N;

    public Evento() {
    }

    public Evento(String C, String N) {
        this.C = C;
        this.N = N;
    }

    public String getC() {
        return C;
    }

    public void setC(String C) {
        this.C = C;
    }

    public String getN() {
        return N;
    }

    public void setN(String N) {
        this.N = N;
    }

}
