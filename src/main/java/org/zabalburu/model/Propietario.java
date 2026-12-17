package org.zabalburu.model;

public class Propietario {

    private final String DNI;
    private final String nombre;
    private final String telefono;
    
    
    public Propietario(String dNI, String nombre, String telefono) {
        DNI = dNI;
        this.nombre = nombre;
        this.telefono = telefono;
    }


    public String getDNI() {
        return DNI;
    }


    public String getNombre() {
        return nombre;
    }


    public String getTelefono() {
        return telefono;
    }


    @Override
    public String toString() {
        return "Propietario [DNI=" + DNI + ", nombre=" + nombre 
        + ", telefono=" + telefono + "]";
    }

    

}
