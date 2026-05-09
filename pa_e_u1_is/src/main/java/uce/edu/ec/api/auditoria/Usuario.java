package uce.edu.ec.api.auditoria;
public class Usuario {

    private String nombre;
    private int edad;
    private int id;

    public Usuario() {
    }

    public Usuario(int edad, int id, String nombre) {
        this.edad = edad;
        this.id = id;
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    

}
