package org.zabalburu.dao;

import java.util.List;

import org.zabalburu.model.Consulta;


public interface ConsultaDAO {

    void insertar(Consulta consulta);

    List<Consulta> listarTodas();

}
