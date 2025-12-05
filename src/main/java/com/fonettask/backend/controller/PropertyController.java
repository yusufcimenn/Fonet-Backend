package com.fonettask.backend.controller;

import com.fonettask.backend.dto.property.PropertyCreateDTO;
import com.fonettask.backend.dto.property.PropertyResponseDTO;
import com.fonettask.backend.service.PropertyService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/properties")
@CrossOrigin("*")
public class PropertyController {


    private final PropertyService propertyService;

    public PropertyController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }


    @PostMapping
    public PropertyResponseDTO add(@RequestBody PropertyCreateDTO dto) {
        return propertyService.addProperty(dto);
    }

    @GetMapping
    public List<PropertyResponseDTO> listAll() {
        return propertyService.listAll();
    }

    @GetMapping("/{id}")
    public PropertyResponseDTO getById(@PathVariable Long id) {
        return propertyService.getById(id);
    }

    @GetMapping("/search")
    public List<PropertyResponseDTO> search(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Integer minArea,
            @RequestParam(required = false) Integer maxArea,
            @RequestParam(required = false) Long minPrice,
            @RequestParam(required = false) Long maxPrice,
            @RequestParam(required = false) String rooms,
            @RequestParam(required = false) Integer floor,
            @RequestParam(required = false) Integer totalFloor,
            @RequestParam(required = false) String heating,
            @RequestParam(required = false) Long sellerId
    ) {
        return propertyService.search(
                type, category, minArea, maxArea,
                minPrice, maxPrice, rooms, floor, totalFloor,
                heating, sellerId
        );
    }


}
