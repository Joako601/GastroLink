package mx.edu.tecdesoftware.GastroLink.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import mx.edu.tecdesoftware.GastroLink.domain.Dish;
import mx.edu.tecdesoftware.GastroLink.domain.service.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dishes")

@Tag(name = "Dish", description = "Manage dishes in the menu")
public class DishController {

    @Autowired
    private DishService dishService;

    @GetMapping("")
    @Operation(summary = "Get all dishes",
            description = "Return a list of all registered dishes")
    @ApiResponse(responseCode = "200", description = "Successful retrieval of dishes")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<Dish>> getAll() {
        return new ResponseEntity<>(dishService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get dish by ID",
            description = "Return a dish by ID if it exists")
    @ApiResponse(responseCode = "200", description = "Dish found")
    @ApiResponse(responseCode = "404", description = "Dish not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Dish> getDish(
            @Parameter(description = "ID of the dish retrieved", example = "12", required = true)
            @PathVariable("id") int dishId) {
        return dishService.getDish(dishId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/available")
    @Operation(summary = "Get available dishes",
            description = "Return all dishes currently marked as active")
    @ApiResponse(responseCode = "200", description = "Successful retrieval of available dishes")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<Dish>> getAvailable() {
        return new ResponseEntity<>(dishService.getAvailable(), HttpStatus.OK);
    }

    @GetMapping("/search")
    @Operation(summary = "Search dishes by name",
            description = "Return dishes whose name matches the given text")
    @ApiResponse(responseCode = "200", description = "Successful search")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<Dish>> searchByName(
            @Parameter(description = "Text to search in dish names", example = "pasta", required = true)
            @RequestParam("name") String name) {
        return new ResponseEntity<>(dishService.searchByName(name), HttpStatus.OK);
    }

    @GetMapping("/available/price/{price}")
    @Operation(summary = "Get available dishes up to a price",
            description = "Return all available dishes with a price less than or equal to the given amount")
    @ApiResponse(responseCode = "200", description = "Successful retrieval of dishes")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<Dish>> getAvailableUpToPrice(
            @Parameter(description = "Maximum price", example = "150.0", required = true)
            @PathVariable("price") double price) {
        return new ResponseEntity<>(dishService.getAvailableUpToPrice(price), HttpStatus.OK);
    }

    @PostMapping("")
    @Operation(summary = "Save a new dish",
            description = "Register a new dish and return the created dish",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, content = @Content(examples = @ExampleObject(name = "Example dish", value = """
                    {
                        "name" : "Spaghetti Carbonara",
                        "price" : "145.50",
                        "details" : "Creamy pasta with bacon and parmesan",
                        "active" : true
                    }"""))))
    @ApiResponse(responseCode = "201", description = "Dish created successfully")
    @ApiResponse(responseCode = "400", description = "Invalid dish data")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "409", description = "Dish conflict")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Dish> save(@RequestBody Dish dish) {
        return new ResponseEntity<>(dishService.save(dish), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a dish by ID",
            description = "Delete a dish if it exists")
    @ApiResponse(responseCode = "200", description = "Dish deleted successfully")
    @ApiResponse(responseCode = "400", description = "Invalid dish ID")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "409", description = "Dish not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Dish> delete(
            @Parameter(description = "ID of the dish to be deleted", example = "12", required = true)
            @PathVariable("id") int dishId) {
        if (dishService.delete(dishId))
            return new ResponseEntity<>(HttpStatus.OK);
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
