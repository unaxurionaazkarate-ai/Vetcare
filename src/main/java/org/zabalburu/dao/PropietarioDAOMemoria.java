package org.zabalburu.dao;

import java.util.ArrayList;
import java.util.List;

import org.zabalburu.model.Propietario;

public class PropietarioDAOMemoria implements PropietarioDAO {
    private final List<Propietario> propietarios = new ArrayList<>();

    @Override
    public void insertar(Propietario propietario) {
        this.propietarios.add(propietario);
       
    }

    @Override
    public Propietario buscarPorDNI(String DNI) {
        for(Propietario propietario : this.propietarios){
            if(propietario.getDNI().equals(DNI)){
                return propietario;
            }
        }
        return null;
    }

    @Override
    public List<Propietario> listarTodos() {
        return new ArrayList<>(this.propietarios);
    }

}
