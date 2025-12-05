package com.fonettask.backend.dto.property;

import lombok.Data;


@Data
public class PropertyCreateDTO {
	
	private Long sellerId;
    private String type;
    private String category;
    private Integer area;
    private String rooms;
    private Integer floor;
    private Integer totalFloor;
    private String heating;
    private Long price;
    
    
    //GETTER
    
    public Long getSellerId() {return sellerId;}
    public String getType() {return type;}
    public String getCategory() {return category;}
    public Integer getArea() {return area;}
    public String getRooms() {return rooms;}
    public Integer getFloor() {return floor;}
    public Integer getTotalFloor() {return totalFloor;}
    public String getHeating() {return heating;}
    public Long getPrice() {return price;}
    
    
    //SETTER
    public void setSellerId(Long sellerId) { this.sellerId = sellerId; }
    public void setType(String type) { this.type = type; }
    public void setCategory(String category) { this.category = category; }
    public void setRooms(String rooms) { this.rooms = rooms; }
    public void setHeating(String heating) { this.heating = heating; }
    public void setFloor(Integer floor) {this.floor = floor;}
    public void setTotalFloor(Integer totalFloor) {this.totalFloor = totalFloor;}
    public void setPrice(Long price) {this.price = price;}
    public void setArea(Integer area) { this.area = area; }
    
    
    
}
