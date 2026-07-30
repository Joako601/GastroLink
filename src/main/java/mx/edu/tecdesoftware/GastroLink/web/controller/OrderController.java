package mx.edu.tecdesoftware.GastroLink.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import mx.edu.tecdesoftware.GastroLink.domain.Order;
import mx.edu.tecdesoftware.GastroLink.domain.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/orders")

@Tag(name = "Order", description = "Manage customer orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("")
    @Operation(summary = "Get all orders",
            description = "Return a list of all registered orders")
    @ApiResponse(responseCode = "200", description = "Successful retrieval of orders")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<Order>> getAll() {
        return new ResponseEntity<>(orderService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get order by ID",
            description = "Return an order by ID if it exists")
    @ApiResponse(responseCode = "200", description = "Order found")
    @ApiResponse(responseCode = "404", description = "Order not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Order> getOrder(
            @Parameter(description = "ID of the order retrieved", example = "45", required = true)
            @PathVariable("id") int orderId) {
        return orderService.getOrder(orderId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/table/{tableId}")
    @Operation(summary = "Get orders by table",
            description = "Return all orders placed for a specific table")
    @ApiResponse(responseCode = "200", description = "Successful retrieval of orders")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<Order>> getByTable(
            @Parameter(description = "Table ID", example = "3", required = true)
            @PathVariable("tableId") Integer tableId) {
        return new ResponseEntity<>(orderService.getByTable(tableId), HttpStatus.OK);
    }

    @GetMapping("/table/{tableId}/ordered")
    @Operation(summary = "Get orders by table ordered by date",
            description = "Return all orders for a table sorted by date and time")
    @ApiResponse(responseCode = "200", description = "Successful retrieval of orders")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<Order>> getByTableOrdered(
            @Parameter(description = "Table ID", example = "3", required = true)
            @PathVariable("tableId") Integer tableId) {
        return new ResponseEntity<>(orderService.getByTableOrdered(tableId), HttpStatus.OK);
    }

    @GetMapping("/range")
    @Operation(summary = "Get orders by date range",
            description = "Return all orders placed between two dates")
    @ApiResponse(responseCode = "200", description = "Successful retrieval of orders")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<Order>> getByDateRange(
            @Parameter(description = "Start date and time", example = "2026-07-01T00:00:00", required = true)
            @RequestParam("start") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @Parameter(description = "End date and time", example = "2026-07-31T23:59:59", required = true)
            @RequestParam("end") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        return new ResponseEntity<>(orderService.getByDateRange(start, end), HttpStatus.OK);
    }

    @PostMapping("")
    @Operation(summary = "Save a new order",
            description = "Register a new order and return the created order",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, content = @Content(examples = @ExampleObject(name = "Example order", value = """
                    {
                        "dateTime" : "2026-07-28T14:30:00",
                        "total" : "350.00",
                        "tableId" : 3
                    }"""))))
    @ApiResponse(responseCode = "201", description = "Order created successfully")
    @ApiResponse(responseCode = "400", description = "Invalid order data")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "409", description = "Order conflict")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Order> save(@RequestBody Order order) {
        return new ResponseEntity<>(orderService.save(order), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an order by ID",
            description = "Delete an order if it exists")
    @ApiResponse(responseCode = "200", description = "Order deleted successfully")
    @ApiResponse(responseCode = "400", description = "Invalid order ID")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "409", description = "Order not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Order> delete(
            @Parameter(description = "ID of the order to be deleted", example = "45", required = true)
            @PathVariable("id") int orderId) {
        if (orderService.delete(orderId))
            return new ResponseEntity<>(HttpStatus.OK);
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
