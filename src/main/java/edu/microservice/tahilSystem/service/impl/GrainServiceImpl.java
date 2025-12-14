package edu.microservice.tahilSystem.service.impl;

import edu.microservice.tahilSystem.dto.GrainDTO;
import edu.microservice.tahilSystem.mapper.GrainMapper;
import edu.microservice.tahilSystem.model.Grain;
import edu.microservice.tahilSystem.repository.GrainRepository;
import edu.microservice.tahilSystem.service.GrainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GrainServiceImpl implements GrainService {

    private final GrainRepository grainRepository;
    private final GrainMapper grainMapper;

    @Autowired
    public GrainServiceImpl(GrainRepository grainRepository, GrainMapper grainMapper) {
        this.grainRepository = grainRepository;
        this.grainMapper = grainMapper;
    }

    @Override
    public List<GrainDTO> getAllGrains() {
        return grainRepository.findAll().stream()
                .map(grainMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public GrainDTO getGrainById(Long id) {
        Grain grain = grainRepository.findById(id).orElse(null);
        return grainMapper.toDTO(grain);
    }
}
