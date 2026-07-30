package mx.edu.tecdesoftware.GastroLink.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import mx.edu.tecdesoftware.GastroLink.domain.Table;
import mx.edu.tecdesoftware.GastroLink.domain.service.TableService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tables")

@Tag(name = "Table", description = "Manage restaurant tables")
public class TableController {

    @Autowired
    private TableService tableService;

    @GetMapping("")
    @Operation(summary = "Get all tables",
            description = "Return a list of all registered tables")
    @ApiResponse(responseCode = "200", description = "Successful retrieval of tables")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<Table>> getAll() {
        return new ResponseEntity<>(tableService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get table by ID",
            description = "Return a table by ID if it exists")
    @ApiResponse(responseCode = "200", description = "Table found")
    @ApiResponse(responseCode = "404", description = "Table not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Table> getTable(
            @Parameter(description = "ID of the table retrieved", example = "3", required = true)
            @PathVariable("id") int tableId) {
        return tableService.getTable(tableId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/active")
    @Operation(summary = "Get active tables",
            description = "Return all tables currently marked as active")
    @ApiResponse(responseCode = "200", description = "Successful retrieval of active tables")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<Table>> getActive() {
        return new ResponseEntity<>(tableService.getActive(), HttpStatus.OK);
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get tables by status",
            description = "Return all tables matching the given status")
    @ApiResponse(responseCode = "200", description = "Successful retrieval of tables")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<Table>> getByStatus(
            @Parameter(description = "Table status", example = "FREE", required = true)
            @PathVariable("status") String status) {
        return new ResponseEntity<>(tableService.getByStatus(status), HttpStatus.OK);
    }

    @GetMapping("/number/{number}")
    @Operation(summary = "Get table by number",
            description = "Return a table by its assigned number")
    @ApiResponse(responseCode = "200", description = "Table found")
    @ApiResponse(responseCode = "404", description = "Table not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Table> getByNumber(
            @Parameter(description = "Table number", example = "7", required = true)
            @PathVariable("number") int number) {
        return tableService.getByNumber(number)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/available/capacity/{capacity}")
    @Operation(summary = "Get available tables by capacity",
            description = "Return active tables with at least the given capacity")
    @ApiResponse(responseCode = "200", description = "Successful retrieval of tables")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<Table>> getAvailableByCapacity(
            @Parameter(description = "Minimum capacity", example = "4", required = true)
            @PathVariable("capacity") int capacity) {
        return new ResponseEntity<>(tableService.getAvailableByCapacity(capacity), HttpStatus.OK);
    }

    @PostMapping("")
    @Operation(summary = "Save a new table",
            description = "Register a new table and return the created table",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, content = @Content(examples = @ExampleObject(name = "Example table", value = """
                    {
                        "number" : "5",
                        "status" : "FREE",
                        "capacity" : 4,
                        "location" : "Terraza",
                        "active" : true
                    }"""))))
    @ApiResponse(responseCode = "201", description = "Table created successfully")
    @ApiResponse(responseCode = "400", description = "Invalid table data")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "409", description = "Table conflict")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Table> save(@RequestBody Table table) {
        return new ResponseEntity<>(tableService.save(table), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a table by ID",
            description = "Delete a table if it exists")
    @ApiResponse(responseCode = "200", description = "Table deleted successfully")
    @ApiResponse(responseCode = "400", description = "Invalid table ID")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "409", description = "Table not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Table> delete(
            @Parameter(description = "ID of the table to be deleted", example = "3", required = true)
            @PathVariable("id") int tableId) {
        if (tableService.delete(tableId))
            return new ResponseEntity<>(HttpStatus.OK);
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
