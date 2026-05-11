package pe.edu.upeu.service;


import pe.edu.upeu.model.Vehiculo;

import java.util.List;

public interface VehiculoService {
    public void  save(Vehiculo v);
    public List<Vehiculo> finAll();
    public void  update(Vehiculo v, int index);
    public void  delete(int index);

}

