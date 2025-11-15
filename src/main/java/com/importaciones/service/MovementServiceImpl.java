package com.importaciones.service;

import com.importaciones.dto.MovementDTO;
import com.importaciones.mapper.MovementMapper;
import com.importaciones.model.Movement;
import com.importaciones.model.Product;
import com.importaciones.model.Supplier;
import com.importaciones.repository.MovementRepository;
import com.importaciones.repository.ProductRepository;
import com.importaciones.repository.SupplierRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MovementServiceImpl implements MovementService {

    private final MovementRepository movementRepository;
    private final ProductRepository productRepository;
    private final SupplierRepository supplierRepository;
    private final MovementMapper movementMapper;

    public MovementServiceImpl(MovementRepository movementRepository, ProductRepository productRepository, SupplierRepository supplierRepository, MovementMapper movementMapper) {
        this.movementRepository = movementRepository;
        this.productRepository = productRepository;
        this.supplierRepository = supplierRepository;
        this.movementMapper = movementMapper;
    }

    @Override
    public List<MovementDTO> getAllMovements() {
        return movementRepository.findAll().stream()
                .map(movementMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public MovementDTO createMovement(MovementDTO movementDTO) {
        // Fetch related entities
        Product product = productRepository.findById(movementDTO.getSku())
                .orElseThrow(() -> new RuntimeException("Product not found with SKU: " + movementDTO.getSku())); // Or a custom exception

        Supplier supplier = null;
        if (movementDTO.getSupplierId() != null) {
            supplier = supplierRepository.findById(movementDTO.getSupplierId())
                    .orElseThrow(() -> new RuntimeException("Supplier not found with ID: " + movementDTO.getSupplierId()));
        }

        // Map DTO to entity, ignoring relationships for now
        Movement movement = movementMapper.toEntity(movementDTO);

        // Set the relationships manually
        movement.setProduct(product);
        movement.setSupplier(supplier);
        
        // Save the new movement
        movement = movementRepository.save(movement);
        
        // Return the DTO of the saved entity
        return movementMapper.toDto(movement);
    }
}
