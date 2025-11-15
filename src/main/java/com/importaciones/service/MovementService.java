package com.importaciones.service;

import com.importaciones.dto.MovementDTO;
import java.util.List;

public interface MovementService {
    List<MovementDTO> getAllMovements();
    MovementDTO createMovement(MovementDTO movementDTO);
}
