package org.zabalburu.dao;

import java.util.List;

import org.zabalburu.domain.Mascota;

public interface MascotaDAO {
    
    void añadir(Mascota mascota);
    Mascota buscarPorId(String chip);
    List<Mascota> listarTodos();
    boolean actualizar(Mascota mascota);
    boolean eliminar(String chip);
}
