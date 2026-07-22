package ec.edu.ups.icc.practica01.products.services;

import org.springframework.http.ResponseEntity;

import ec.edu.ups.icc.practica01.products.dtos.OperationResponseDto;
import ec.edu.ups.icc.practica01.products.dtos.ProductsResponseDto;

public interface ProductService {

    ProductsResponseDto getActiveProducts();

    ProductsResponseDto getLowStockExpensiveProducts();

    ProductsResponseDto getActiveProductsByCategory(String category);

    ResponseEntity<OperationResponseDto> deactivateProduct(Long id);

}
