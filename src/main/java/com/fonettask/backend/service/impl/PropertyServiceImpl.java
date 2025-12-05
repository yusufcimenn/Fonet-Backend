package com.fonettask.backend.service.impl;


import com.fonettask.backend.dto.property.PropertyCreateDTO;
import com.fonettask.backend.dto.property.PropertyResponseDTO;
import com.fonettask.backend.entity.Property;
import com.fonettask.backend.entity.User;
import com.fonettask.backend.repository.PropertyRepository;
import com.fonettask.backend.repository.UserRepository;
import com.fonettask.backend.service.PropertyService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PropertyServiceImpl implements PropertyService {

    private final PropertyRepository propertyRepository;
    private final UserRepository userRepository;

 
    public PropertyServiceImpl(PropertyRepository propertyRepository,
                               UserRepository userRepository) {
        this.propertyRepository = propertyRepository;
        this.userRepository = userRepository;
    }

    public PropertyResponseDTO addProperty(PropertyCreateDTO dto) {

        User seller = userRepository.findById(dto.getSellerId())
                .orElseThrow(() -> new RuntimeException("Seller bulunamadı"));

        Property property = new Property();
        property.setType(dto.getType());
        property.setCategory(dto.getCategory());
        property.setArea(dto.getArea());
        property.setRooms(dto.getRooms());
        property.setFloor(dto.getFloor());
        property.setTotalFloor(dto.getTotalFloor());
        property.setHeating(dto.getHeating());
        property.setPrice(dto.getPrice());
        property.setSeller(seller);

        Property saved = propertyRepository.save(property);

        return convertToDTO(saved);
    }

    private PropertyResponseDTO convertToDTO(Property p) {
        PropertyResponseDTO dto = new PropertyResponseDTO();
        dto.setId(p.getId());
        dto.setType(p.getType());
        dto.setCategory(p.getCategory());
        dto.setArea(p.getArea());
        dto.setRooms(p.getRooms());
        dto.setFloor(p.getFloor());
        dto.setTotalFloor(p.getTotalFloor());
        dto.setHeating(p.getHeating());
        dto.setPrice(p.getPrice());
        dto.setSellerId(p.getSeller().getId());
        dto.setSellerName(p.getSeller().getFullName());
        return dto;
    }

	@Override
	public List<PropertyResponseDTO> listAll() {
		return propertyRepository.findAll()
	            .stream()
	            .map(this::convertToDTO)
	            .toList();
	}

	@Override
	public PropertyResponseDTO getById(Long id) {
		Property p = propertyRepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("İlan bulunamadı: " + id));

	    return convertToDTO(p);
	}

	@Override
	public List<PropertyResponseDTO> search(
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
	) {

	    List<Property> list = propertyRepository.findAll();

	    if (type != null && !type.isEmpty()) {
	        list = list.stream().filter(p -> p.getType().equalsIgnoreCase(type)).toList();
	    }

	    if (category != null && !category.isEmpty()) {
	        list = list.stream().filter(p -> p.getCategory().equalsIgnoreCase(category)).toList();
	    }

	    if (minArea != null) {
	        list = list.stream().filter(p -> p.getArea() >= minArea).toList();
	    }

	    if (maxArea != null) {
	        list = list.stream().filter(p -> p.getArea() <= maxArea).toList();
	    }

	    if (minPrice != null) {
	        list = list.stream().filter(p -> p.getPrice() >= minPrice).toList();
	    }

	    if (maxPrice != null) {
	        list = list.stream().filter(p -> p.getPrice() <= maxPrice).toList();
	    }

	    if (rooms != null && !rooms.isEmpty()) {
	        list = list.stream().filter(p -> p.getRooms().equalsIgnoreCase(rooms)).toList();
	    }

	    if (floor != null) {
	        list = list.stream().filter(p -> p.getFloor() == floor).toList();
	    }

	    if (totalFloor != null) {
	        list = list.stream().filter(p -> p.getTotalFloor() == totalFloor).toList();
	    }

	    if (heating != null && !heating.isEmpty()) {
	        list = list.stream().filter(p -> p.getHeating().equalsIgnoreCase(heating)).toList();
	    }

	    if (sellerId != null) {
	        list = list.stream().filter(p -> p.getSeller().getId().equals(sellerId)).toList();
	    }

	    return list.stream().map(this::convertToDTO).toList();
	}

}

