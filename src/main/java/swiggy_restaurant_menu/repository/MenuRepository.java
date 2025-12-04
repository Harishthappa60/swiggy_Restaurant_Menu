package swiggy_restaurant_menu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import swiggy_restaurant_menu.model.FoodItem;

import java.util.List;

@Repository
public interface MenuRepository extends JpaRepository<FoodItem,Long> {
    List<FoodItem>findByRestaurantId(Long restaurantId);
    List<FoodItem>findByCategoryIgnoreCase(String category);
    List<FoodItem>findByVeg(Boolean veg);
    List<FoodItem>findByRestaurantIdAndVeg(Long restaurantId, Boolean veg);
}
