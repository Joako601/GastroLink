package mx.edu.tecdesoftware.GastroLink.domain.service;

import mx.edu.tecdesoftware.GastroLink.domain.Table;
import mx.edu.tecdesoftware.GastroLink.domain.repository.TableRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TableService {

    @Autowired
    private TableRepository tableRepository;

    public List<Table> getAll() {
        return tableRepository.getAll();
    }

    public Optional<Table> getTable(int tableId) {
        return tableRepository.getTable(tableId);
    }

    public List<Table> getActive() {
        return tableRepository.getActive();
    }

    public List<Table> getByStatus(String status) {
        return tableRepository.getByStatus(status);
    }

    public Optional<Table> getByNumber(int number) {
        return tableRepository.getByNumber(number);
    }

    public List<Table> getAvailableByCapacity(int capacity) {
        return tableRepository.getAvailableByCapacity(capacity);
    }

    public Table save(Table table) {
        return tableRepository.save(table);
    }

    public boolean delete(int tableId) {
        if (getTable(tableId).isPresent()) {
            tableRepository.delete(tableId);
            return true;
        }

        return false;
    }
}