package ec.edu.ups.icc.practica01.products.services;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ec.edu.ups.icc.practica01.products.dtos.OperationResponseDto;
import ec.edu.ups.icc.practica01.products.dtos.ProductsResponseDto;
import ec.edu.ups.icc.practica01.products.entities.ProductEntity;
import ec.edu.ups.icc.practica01.products.mappers.ProductMapper;
import ec.edu.ups.icc.practica01.products.repositories.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {

    private static final String ACTIVE = "S";
    private static final String INACTIVE = "N";

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public ProductsResponseDto getActiveProducts() {
        var products = productRepository.findByActive(ACTIVE)
                .stream()
                .map(ProductMapper::toResponse)
                .toList();

        return new ProductsResponseDto(products.size(), products);
    }

    @Override
    public ProductsResponseDto getLowStockExpensiveProducts() {
        var products = productRepository.findByActiveAndPriceGreaterThanAndStockLessThan(ACTIVE, 500.0, 10)
                .stream()
                .map(ProductMapper::toResponse)
                .toList();

        return new ProductsResponseDto(products.size(), products);
    }

    @Override
    public ProductsResponseDto getActiveProductsByCategory(String category) {
        var products = productRepository.findByActiveAndCategoryIgnoreCase(ACTIVE, category)
                .stream()
                .map(ProductMapper::toResponse)
                .toList();

        return new ProductsResponseDto(products.size(), products);
    }

    @Override
    @Transactional
    public ResponseEntity<OperationResponseDto> deactivateProduct(Long id) {
        ProductEntity entity = productRepository.findById(id).orElse(null);

        if (entity == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(new OperationResponseDto("Product not found"));
        }

        if (INACTIVE.equals(entity.getActive())) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(new OperationResponseDto("Product is already deactivated"));
        }

        entity.setActive(INACTIVE);
        productRepository.save(entity);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new OperationResponseDto("Product deactivated successfully"));
    }

}
