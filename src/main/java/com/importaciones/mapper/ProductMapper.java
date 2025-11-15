package com.importaciones.mapper;

import com.importaciones.dto.ProductDTO;
import com.importaciones.model.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductDTO toDto(Product product);
    Product toEntity(ProductDTO productDTO);
}
