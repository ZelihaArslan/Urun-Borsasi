package edu.microservice.tahilSystem.service;

import edu.microservice.tahilSystem.dto.GrainDTO;
import java.util.List;

public interface GrainService {
    List<GrainDTO> getAllGrains();
    GrainDTO getGrainById(Long id);
}
