package com.fonettask.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fonettask.backend.entity.Property;
import java.util.List;

public interface PropertyRepository extends JpaRepository<Property, Long> {

	
	List<Property> findBySellerId(Long sellerId);

   
    List<Property> findByPriceBetween(Long min, Long max);
    
    //TODO devamı da yapılacak
}
