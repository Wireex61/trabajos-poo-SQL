package pe.edu.upeu.service;

import pe.edu.upeu.model.Vehiculo;
import pe.edu.upeu.repository.VehiculoRepository;
import java.util.List;

public class VehiculoServiceImp implements VehiculoService {

    private final VehiculoRepository vr = VehiculoRepository.getInstance();
    private static final VehiculoService instance = new VehiculoServiceImp();

    private VehiculoServiceImp() {}

    public static VehiculoService getInstance() {
        return instance;
    }

    @Override
    public void save(Vehiculo v) {
        vr.save(v);
    }

    // Usamos finAll con una sola 'L' para que coincida EXACTAMENTE con tu interfaz
    @Override
    public List<Vehiculo> finAll() {
        if (vr.findAll().isEmpty()) {
            vr.cargarDatos();
        }
        return vr.findAll();
    }

    @Override
    public void update(Vehiculo v, int index) {
        // Usamos la placa del vehículo como identificador String para el repositorio
        vr.update(v, v.getPlaca());
    }

    @Override
    public void delete(int index) {
        // El error ocurre aquí porque 'index' es int y el repo quiere String.
        // Como no tenemos la placa aquí, primero debemos obtener el vehículo
        // de la lista usando el índice para luego sacar su placa.

        Vehiculo v = vr.findAll().get(index);
        vr.delete(v.getPlaca());
    }
}


