package ec.edu.ups.icc.practica01.products.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import ec.edu.ups.icc.practica01.products.entities.ProductEntity;

public interface ProductRepository extends JpaRepository<ProductEntity, Long> {

    List<ProductEntity> findByActive(String active);

    List<ProductEntity> findByActiveAndPriceGreaterThanAndStockLessThan(
            String active,
            Double price,
            Integer stock
    );

    List<ProductEntity> findByActiveAndCategoryIgnoreCase(
            String active,
            String category
    );

}
