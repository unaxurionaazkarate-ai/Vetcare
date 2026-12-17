package org.zabalburu.dao;

import java.util.List;

import org.zabalburu.model.Mascota;

public interface MascotaDAO {
    
    void añadir(Mascota mascota);
    Mascota buscarPorChip(String chip);
    List<Mascota> listarTodos();
    boolean actualizar(Mascota mascota);
    boolean eliminar(String chip);
}
