package ec.edu.ups.icc.practica01.products.mappers;

import ec.edu.ups.icc.practica01.products.dtos.ProductResponseDto;
import ec.edu.ups.icc.practica01.products.entities.ProductEntity;

public class ProductMapper {

    public static ProductResponseDto toResponse(ProductEntity entity) {
        ProductResponseDto response = new ProductResponseDto();
        response.setId(entity.getId());
        response.setName(entity.getName());
        response.setCategory(entity.getCategory());
        response.setPrice(entity.getPrice());
        response.setStock(entity.getStock());

        return response;
    }

}
