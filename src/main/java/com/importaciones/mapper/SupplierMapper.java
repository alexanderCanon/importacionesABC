package com.importaciones.mapper;

import com.importaciones.dto.SupplierDTO;
import com.importaciones.model.Supplier;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SupplierMapper {
    SupplierDTO toDto(Supplier supplier);
    Supplier toEntity(SupplierDTO supplierDTO);
}
