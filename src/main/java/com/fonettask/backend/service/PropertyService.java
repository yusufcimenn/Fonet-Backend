package com.fonettask.backend.service;

import com.fonettask.backend.dto.property.PropertyCreateDTO;
import com.fonettask.backend.dto.property.PropertyResponseDTO;

import java.util.List;

public interface PropertyService {

    PropertyResponseDTO addProperty(PropertyCreateDTO dto);

    List<PropertyResponseDTO> listAll();

    PropertyResponseDTO getById(Long id);

    List<PropertyResponseDTO> search(
            String type,
            String category,
            Integer minArea,
            Integer maxArea,
            Long minPrice,
            Long maxPrice,
            String rooms,
            Integer floor,
            Integer totalFloor,
            String heating,
            Long sellerId
    );

}
