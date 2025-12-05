package com.fonettask.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "properties")
public class Property {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type;
    private String category;
    private Integer area;
    private String rooms;
    private Integer floor;
    private Integer totalFloor;
    private String heating;
    private Long price;

    @ManyToOne
    @JoinColumn(name = "seller_id")
    private User seller;

    // GETTERS
    public Long getId() { return id; }   
    public String getType() { return type; }   
    public String getCategory() { return category; }    
    public Integer getArea() { return area; }   
    public String getRooms() { return rooms; }   
    public Integer getFloor() { return floor; }  
    public Integer getTotalFloor() { return totalFloor; }
    public String getHeating() { return heating; } 
    public Long getPrice() { return price; }  
    public User getSeller() { return seller; }
   
    
    //SETTER
    
    public void setId(Long id) { this.id = id; }
    public void setType(String type) { this.type = type; }
    public void setCategory(String category) { this.category = category; }
    public void setArea(Integer area) { this.area = area; }
    public void setRooms(String rooms) { this.rooms = rooms; }
    public void setFloor(Integer floor) { this.floor = floor; }
    public void setTotalFloor(Integer totalFloor) { this.totalFloor = totalFloor; }
    public void setHeating(String heating) { this.heating = heating; }
    public void setPrice(Long price) { this.price = price; }
    public void setSeller(User seller) { this.seller = seller; }
}
