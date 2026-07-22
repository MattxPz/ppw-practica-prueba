package ec.edu.ups.icc.practica01.products.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ec.edu.ups.icc.practica01.products.dtos.OperationResponseDto;
import ec.edu.ups.icc.practica01.products.dtos.ProductsResponseDto;
import ec.edu.ups.icc.practica01.products.services.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductsController {

    private final ProductService service;

    public ProductsController(ProductService service) {
        this.service = service;
    }

    @GetMapping("/active")
    public ProductsResponseDto getActiveProducts() {
        return service.getActiveProducts();
    }

    @GetMapping("/low-stock-expensive")
    public ProductsResponseDto getLowStockExpensiveProducts() {
        return service.getLowStockExpensiveProducts();
    }

    @GetMapping("/category/{category}")
    public ProductsResponseDto getActiveProductsByCategory(@PathVariable String category) {
        return service.getActiveProductsByCategory(category);
    }

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<OperationResponseDto> deactivateProduct(@PathVariable Long id) {
        return service.deactivateProduct(id);
    }

}
