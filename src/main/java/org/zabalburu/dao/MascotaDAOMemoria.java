package org.zabalburu.dao;

import java.util.ArrayList;
import java.util.List;

import org.zabalburu.model.Mascota;

public class MascotaDAOMemoria implements MascotaDAO{
    private final List<Mascota> mascotas= new ArrayList<>();

    @Override
    public void añadir(Mascota mascota) {
      this.mascotas.add(mascota);
    }

    @Override
    public Mascota buscarPorChip(String chip) {
       for( Mascota mascota : this.mascotas){
        if(mascota.getChip().equals(chip)){
            return mascota;
        }

        }
        return null;
    }

    @Override
    public List<Mascota> listarTodos() {
        return new ArrayList<>(this.mascotas);
    }

    @Override
    public boolean actualizar(Mascota mascota) {
       for(int i=0; i < this.mascotas.size(); i++){
        if(this.mascotas.get(i).getChip().equalsIgnoreCase(mascota.getChip())){
            this.mascotas.set(i,mascota);
            return true;
        }

       }
       return false;
    }

    @Override
    public boolean eliminar(String chip) {
       for(int i=0;i<this.mascotas.size(); i++){
        if(this.mascotas.get(i).getChip().equalsIgnoreCase(chip)){
            this.mascotas.remove(i);
            return true;
        }
       }
       return false;
    }


}
