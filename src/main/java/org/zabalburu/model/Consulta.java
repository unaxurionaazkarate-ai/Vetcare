package org.zabalburu.model;

import java.time.LocalDate;

public class Consulta {

    private final String id;
    private final String motivo;
    private final double importe;
    private final Mascota mascota;
    private final LocalDate fecha;
    
    
    public Consulta(String id, String motivo, double importe, Mascota mascota, LocalDate fecha) {
        this.id = id;
        this.motivo = motivo;
        this.importe = importe;
        this.mascota = mascota;
        this.fecha = fecha;

        
    }


    public String getId() {
        return id;
    }


    public String getMotivo() {
        return motivo;
    }


    public double getImporte() {
        return importe;
    }


    public Mascota getMascota() {
        return mascota;
    }


    public LocalDate getFecha() {
        return fecha;
    }


    @Override
    public String toString() {
        return "Consulta [id=" + id + ", motivo=" + motivo + ", importe=" 
        + importe + ", mascota=" + mascota
                + ", fecha=" + fecha + "]";
    }

    

}
