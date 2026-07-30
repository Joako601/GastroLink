package mx.edu.tecdesoftware.GastroLink.domain.repository;

import mx.edu.tecdesoftware.GastroLink.domain.Table;

import java.util.List;
import java.util.Optional;

public interface TableRepository {
    List<Table> getAll();
    Optional<Table> getTable(int tableId);
    List<Table> getActive();
    List<Table> getByStatus(String status);
    Optional<Table> getByNumber(int number);
    List<Table> getAvailableByCapacity(int capacity);
    Table save(Table table);
    void delete(int tableId);
}