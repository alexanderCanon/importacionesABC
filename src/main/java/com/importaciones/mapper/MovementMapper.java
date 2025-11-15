package com.importaciones.mapper;

import com.importaciones.dto.MovementDTO;
import com.importaciones.model.Movement;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MovementMapper {

    @Mapping(source = "product.sku", target = "sku")
    @Mapping(source = "supplier.supplierId", target = "supplierId")
    MovementDTO toDto(Movement movement);

    @Mapping(target = "product", ignore = true)
    @Mapping(target = "supplier", ignore = true)
    @Mapping(target = "movementId", ignore = true)
    Movement toEntity(MovementDTO movementDTO);
}
