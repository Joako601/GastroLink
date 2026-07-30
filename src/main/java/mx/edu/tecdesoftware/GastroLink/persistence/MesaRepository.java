package mx.edu.tecdesoftware.GastroLink.persistence;

import mx.edu.tecdesoftware.GastroLink.domain.Table;
import mx.edu.tecdesoftware.GastroLink.domain.repository.TableRepository;
import mx.edu.tecdesoftware.GastroLink.persistence.crud.MesaCrudRepository;
import mx.edu.tecdesoftware.GastroLink.persistence.entity.Mesa;
import mx.edu.tecdesoftware.GastroLink.persistence.mapper.TableMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class MesaRepository implements TableRepository {

    @Autowired
    private MesaCrudRepository mesaCrudRepository;
    @Autowired
    private TableMapper tableMapper;

    // SELECT * FROM mesas
    public List<Table> getAll() {
        List<Mesa> mesas = (List<Mesa>) mesaCrudRepository.findAll();
        return mesas.stream().map(tableMapper::toTable).toList();
    }

    // SELECT * FROM mesas WHERE id = ?
    public Optional<Table> getTable(int tableId) {
        return mesaCrudRepository.findById(tableId)
                .map(tableMapper::toTable);
    }

    // SELECT * FROM mesas WHERE activa = true
    public List<Table> getActive() {
        return mesaCrudRepository.findByActivaTrue()
                .stream().map(tableMapper::toTable).toList();
    }

    // SELECT * FROM mesas WHERE estado = ?
    public List<Table> getByStatus(String status) {
        return mesaCrudRepository.findByEstado(status)
                .stream().map(tableMapper::toTable).toList();
    }

    // SELECT * FROM mesas WHERE numero = ?
    public Optional<Table> getByNumber(int number) {
        return mesaCrudRepository.findByNumero(number)
                .map(tableMapper::toTable);
    }

    // SELECT * FROM mesas WHERE capacidad >= ? AND activa = true
    public List<Table> getAvailableByCapacity(int capacity) {
        return mesaCrudRepository.findByCapacidadGreaterThanEqualAndActivaTrue(capacity)
                .stream().map(tableMapper::toTable).toList();
    }

    // Guardar (insertar o actualizar) una mesa
    public Table save(Table table) {
        Mesa mesa = tableMapper.toMesa(table);
        return tableMapper.toTable(mesaCrudRepository.save(mesa));
    }

    // Eliminar una mesa por id
    public void delete(int tableId) {
        mesaCrudRepository.deleteById(tableId);
    }
}