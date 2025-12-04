package swiggy_restaurant_menu.service;
import swiggy_restaurant_menu.menuItemDTO.FoodItemDTO;
import swiggy_restaurant_menu.model.FoodItem;

import java.util.List;


public interface MenuService {
    public FoodItem addItem(FoodItemDTO dto);

    public List<FoodItemDTO> getAllItems();

    public FoodItemDTO UpdateItem(Long id, FoodItemDTO dto);

    public String deleteItem(Long id);

    public List<FoodItem> findByRestaurantId(Long restaurantId);

    public List<FoodItem> findByCategoryIgnoreCase(String category);

    public List<FoodItem> findByVeg(Boolean veg);

    public List<FoodItem> findByRestaurantIdAndVeg(Long restaurantId, Boolean veg);

    //convert entity to dto

}
