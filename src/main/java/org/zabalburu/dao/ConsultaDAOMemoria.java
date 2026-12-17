package org.zabalburu.dao;

import java.util.ArrayList;
import java.util.List;

import org.zabalburu.model.Consulta;

public class ConsultaDAOMemoria implements  ConsultaDAO{
    private final List<Consulta> consultas = new ArrayList<>();

    @Override
    public void insertar(Consulta consulta) {
        this.consultas.add(consulta);
    }

    @Override
    public List<Consulta> listarTodas() {
        return new ArrayList<>(this.consultas);
    }

}
