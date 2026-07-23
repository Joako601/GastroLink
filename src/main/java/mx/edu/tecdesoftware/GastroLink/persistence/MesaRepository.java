package mx.edu.tecdesoftware.GastroLink.persistence;

import mx.edu.tecdesoftware.GastroLink.persistence.crud.MesaCrudRepository;
import mx.edu.tecdesoftware.GastroLink.persistence.entity.Mesa;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class MesaRepository {

    @Autowired
    private MesaCrudRepository mesaCrudRepository;

    // SELECT * FROM mesas
    public List<Mesa> getAll() {
        return (List<Mesa>) mesaCrudRepository.findAll();
    }

    // SELECT * FROM mesas WHERE id = ?
    public Optional<Mesa> getMesa(int mesaId) {
        return mesaCrudRepository.findById(mesaId);
    }

    // SELECT * FROM mesas WHERE activa = true
    public List<Mesa> getActivas() {
        return mesaCrudRepository.findByActivaTrue();
    }

    // SELECT * FROM mesas WHERE estado = ?
    public List<Mesa> getByEstado(String estado) {
        return mesaCrudRepository.findByEstado(estado);
    }

    // SELECT * FROM mesas WHERE numero = ?
    public Optional<Mesa> getByNumero(int numero) {
        return mesaCrudRepository.findByNumero(numero);
    }

    // SELECT * FROM mesas WHERE capacidad >= ? AND activa = true
    public List<Mesa> getDisponiblesPorCapacidad(int capacidad) {
        return mesaCrudRepository.findByCapacidadGreaterThanEqualAndActivaTrue(capacidad);
    }

    // Guardar (insertar o actualizar) una mesa
    public Mesa save(Mesa mesa) {
        return mesaCrudRepository.save(mesa);
    }

    // Eliminar una mesa por id
    public void delete(int mesaId) {
        mesaCrudRepository.deleteById(mesaId);
    }
}