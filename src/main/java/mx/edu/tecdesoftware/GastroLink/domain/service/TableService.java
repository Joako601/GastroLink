package mx.edu.tecdesoftware.GastroLink.domain.service;

import mx.edu.tecdesoftware.GastroLink.domain.Table;
import mx.edu.tecdesoftware.GastroLink.domain.repository.TableRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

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
        if (table.getCapacity() == null || table.getCapacity() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Table capacity must be greater than zero");
        }
        if (table.getNumber() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Table number is required");
        }

        Optional<Table> existing = tableRepository.getByNumber(table.getNumber());
        boolean numberTakenByAnother = existing.isPresent()
                && !existing.get().getTableId().equals(table.getTableId());
        if (numberTakenByAnother) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "A table with number " + table.getNumber() + " already exists");
        }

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