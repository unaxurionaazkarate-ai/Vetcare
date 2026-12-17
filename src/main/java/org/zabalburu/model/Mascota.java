package org.zabalburu.model;

import java.time.LocalDate;

public final class Mascota {

    private final String nombre;
    private final String chip;
    private final String especie;
    private final LocalDate fechaNacimiento;
    private final EstadoMascota estado;

public Mascota(String nombre, String especie,String chip,LocalDate fechaNacimiento, EstadoMascota estado){
    if(nombre == null||nombre.isBlank()){
        throw new IllegalArgumentException("Error, el nombre no puede ser null ni estar vacío");
    }
     this.nombre =nombre ;

    if(especie== null||especie.isBlank()){
        this.especie = "DESCONOCIDA";
    }else{
        this.especie =  especie;
    }
    if(chip == null||chip.isBlank()){
        throw new IllegalArgumentException("Error, el chip no puede ser null ni estar vacío");
    }
        this.chip= chip;

    if(fechaNacimiento == null){
        throw new IllegalArgumentException("Error, la fecha de nacimiento no puede ser nula");
    }else if(fechaNacimiento.isAfter(LocalDate.now())){
        throw new IllegalArgumentException("Error, la fecha de nacimiento no puede ser futura");
    }else{
           this.fechaNacimiento = fechaNacimiento;
    
        this.estado = estado;
    }
}

    public String getNombre() {
        return nombre;
    }

    public String getChip() {
        return chip;
    }

    public String getEspecie() {
        return especie;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public EstadoMascota getEstado() {
        return estado;
    }


    @Override
    public String toString() {
        return "Mascota [nombre=" + nombre + ", chip=" + chip + ", especie=" + especie + ", fechaNacimiento="
                + fechaNacimiento + "]";
    }

    
}