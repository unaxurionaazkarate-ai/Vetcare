package org.zabalburu.dao;

import java.util.List;

import org.zabalburu.model.Propietario;

public interface PropietarioDAO {

    void insertar(Propietario propietario);

    Propietario buscarPorDNI(String DNI);

    List<Propietario> listarTodos();

    

}
