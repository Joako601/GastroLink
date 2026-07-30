package mx.edu.tecdesoftware.GastroLink.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import mx.edu.tecdesoftware.GastroLink.domain.OrderDetail;
import mx.edu.tecdesoftware.GastroLink.domain.service.OrderDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order-details")

@Tag(name = "OrderDetail", description = "Manage the dishes included in each order")
public class OrderDetailController {

    @Autowired
    private OrderDetailService orderDetailService;

    @GetMapping("")
    @Operation(summary = "Get all order details",
            description = "Return a list of all registered order details")
    @ApiResponse(responseCode = "200", description = "Successful retrieval of order details")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<OrderDetail>> getAll() {
        return new ResponseEntity<>(orderDetailService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get order detail by ID",
            description = "Return an order detail by ID if it exists")
    @ApiResponse(responseCode = "200", description = "Order detail found")
    @ApiResponse(responseCode = "404", description = "Order detail not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<OrderDetail> getDetail(
            @Parameter(description = "ID of the order detail retrieved", example = "10", required = true)
            @PathVariable("id") int orderDetailId) {
        return orderDetailService.getDetail(orderDetailId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/order/{orderId}")
    @Operation(summary = "Get details by order",
            description = "Return all details belonging to a specific order")
    @ApiResponse(responseCode = "200", description = "Successful retrieval of order details")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<OrderDetail>> getByOrder(
            @Parameter(description = "Order ID", example = "45", required = true)
            @PathVariable("orderId") Integer orderId) {
        return new ResponseEntity<>(orderDetailService.getByOrder(orderId), HttpStatus.OK);
    }

    @GetMapping("/dish/{dishId}")
    @Operation(summary = "Get details by dish",
            description = "Return all order details that include a specific dish")
    @ApiResponse(responseCode = "200", description = "Successful retrieval of order details")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<OrderDetail>> getByDish(
            @Parameter(description = "Dish ID", example = "12", required = true)
            @PathVariable("dishId") Integer dishId) {
        return new ResponseEntity<>(orderDetailService.getByDish(dishId), HttpStatus.OK);
    }

    @PostMapping("")
    @Operation(summary = "Save a new order detail",
            description = "Register a new order detail and return the created record",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, content = @Content(examples = @ExampleObject(name = "Example order detail", value = """
                    {
                        "quantity" : 2,
                        "subtotal" : "291.00",
                        "orderId" : 45,
                        "dishId" : 12
                    }"""))))
    @ApiResponse(responseCode = "201", description = "Order detail created successfully")
    @ApiResponse(responseCode = "400", description = "Invalid order detail data")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "409", description = "Order detail conflict")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<OrderDetail> save(@RequestBody OrderDetail orderDetail) {
        return new ResponseEntity<>(orderDetailService.save(orderDetail), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an order detail by ID",
            description = "Delete an order detail if it exists")
    @ApiResponse(responseCode = "200", description = "Order detail deleted successfully")
    @ApiResponse(responseCode = "400", description = "Invalid order detail ID")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "409", description = "Order detail not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<OrderDetail> delete(
            @Parameter(description = "ID of the order detail to be deleted", example = "10", required = true)
            @PathVariable("id") int orderDetailId) {
        if (orderDetailService.delete(orderDetailId))
            return new ResponseEntity<>(HttpStatus.OK);
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
