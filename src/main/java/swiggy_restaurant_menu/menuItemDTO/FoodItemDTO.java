package swiggy_restaurant_menu.menuItemDTO;

import lombok.Builder;

@Builder
public class FoodItemDTO {
  private   Long id;
  private Long restaurantId;
  private String name;
  private String description;
  private Double price;
  private String category;
  private Boolean veg;
  private Boolean available=true;

  public FoodItemDTO() {
  }

  public FoodItemDTO(Long id, Long restaurantId, String name, String description, Double price, String category, Boolean veg, Boolean available) {
    this.id = id;
    this.restaurantId = restaurantId;
    this.name = name;
    this.description = description;
    this.price = price;
    this.category = category;
    this.veg = veg;
    this.available = available;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Long getRestaurantId() {
    return restaurantId;
  }

  public void setRestaurantId(Long restaurantId) {
    this.restaurantId = restaurantId;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public Double getPrice() {
    return price;
  }

  public void setPrice(Double price) {
    this.price = price;
  }

  public String getCategory() {
    return category;
  }

  public void setCategory(String category) {
    this.category = category;
  }

  public Boolean getVeg() {
    return veg;
  }

  public void setVeg(Boolean veg) {
    this.veg = veg;
  }

  public Boolean getAvailable() {
    return available;
  }

  public void setAvailable(Boolean available) {
    this.available = available;
  }
}
