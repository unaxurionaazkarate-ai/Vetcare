package org.zabalburu.controller;

import org.zabalburu.dao.ConsultaDAO;
import org.zabalburu.dao.MascotaDAO;
import org.zabalburu.dao.PropietarioDAO;

public class ClinicaController {
    private final MascotaDAO mascotaDAO;
    private final PropietarioDAO propietarioDAO;
    private final ConsultaDAO consultaDAO;
   
    public ClinicaController(MascotaDAO mascotaDAO, PropietarioDAO propietarioDAO, ConsultaDAO consultaDAO) {
        this.mascotaDAO = mascotaDAO;
        this.propietarioDAO = propietarioDAO;
        this.consultaDAO = consultaDAO;
    }

    public boolean registrarMascota(String nombre){
        
    }

    

    
    

}
