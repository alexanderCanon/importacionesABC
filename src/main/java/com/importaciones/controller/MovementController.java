package com.importaciones.controller;

import com.importaciones.dto.MovementDTO;
import com.importaciones.service.MovementService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movements")
public class MovementController {

    private final MovementService movementService;

    public MovementController(MovementService movementService) {
        this.movementService = movementService;
    }

    @GetMapping
    public ResponseEntity<List<MovementDTO>> getAllMovements() {
        return ResponseEntity.ok(movementService.getAllMovements());
    }

    @PostMapping
    public ResponseEntity<MovementDTO> createMovement(@RequestBody MovementDTO movementDTO) {
        try {
            MovementDTO createdMovement = movementService.createMovement(movementDTO);
            return ResponseEntity.ok(createdMovement);
        } catch (RuntimeException e) {
            // A more specific exception handling would be better in a real app
            return ResponseEntity.badRequest().build();
        }
    }
}
