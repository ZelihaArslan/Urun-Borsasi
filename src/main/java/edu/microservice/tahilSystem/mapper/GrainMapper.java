package edu.microservice.tahilSystem.mapper;

import edu.microservice.tahilSystem.dto.GrainDTO;
import edu.microservice.tahilSystem.model.Grain;
import org.springframework.stereotype.Component;

@Component
public class GrainMapper {

    public GrainDTO toDTO(Grain grain) {
        if (grain == null) {
            return null;
        }
        GrainDTO dto = new GrainDTO();
        dto.setId(grain.getId());
        dto.setName(grain.getName());
        dto.setIndexValue(grain.getIndexValue());
        dto.setPrice(grain.getPrice());
        dto.setImagePath(grain.getImagePath());
        dto.setDescription(grain.getDescription());
        return dto;
    }

    public Grain toEntity(GrainDTO dto) {
        if (dto == null) {
            return null;
        }
        Grain grain = new Grain();
        grain.setId(dto.getId());
        grain.setName(dto.getName());
        grain.setIndexValue(dto.getIndexValue());
        grain.setPrice(dto.getPrice());
        grain.setImagePath(dto.getImagePath());
        grain.setDescription(dto.getDescription());
        return grain;
    }
}
