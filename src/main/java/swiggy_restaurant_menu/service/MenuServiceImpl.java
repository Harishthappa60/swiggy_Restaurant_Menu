package swiggy_restaurant_menu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import swiggy_restaurant_menu.menuItemDTO.FoodItemDTO;
import swiggy_restaurant_menu.model.FoodItem;
import swiggy_restaurant_menu.repository.MenuRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MenuServiceImpl implements MenuService {
    @Autowired
    private final MenuRepository repository;

    public MenuServiceImpl(MenuRepository repository) {
        this.repository = repository;
    }

    private FoodItemDTO convertToDTO(FoodItem foodItem) {
        FoodItemDTO dto = new FoodItemDTO();
        dto.setName(foodItem.getName());
        dto.setDescription(foodItem.getDescription());
        dto.setPrice(foodItem.getPrice());
        dto.setCategory(foodItem.getCategory());
        dto.setVeg(foodItem.getVeg());
        dto.setAvailable(foodItem.getAvailable());
        return dto;
    }

    private FoodItem convertToEntity(FoodItemDTO dto) {
        FoodItem foodItem = new FoodItem();
        foodItem.setName(dto.getName());
        foodItem.setDescription(dto.getDescription());
        foodItem.setPrice(dto.getPrice());
        foodItem.setCategory(dto.getCategory());
        foodItem.setVeg(dto.getVeg());
        foodItem.setAvailable(dto.getAvailable());
        return foodItem;
    }


    @Override
    public FoodItem addItem(FoodItemDTO dto) {
        FoodItem foodItem=FoodItem.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .price(dto.getPrice())
                .category(dto.getCategory())
                .veg(dto.getVeg())
                .available(dto.getAvailable())
                .restaurantId(dto.getRestaurantId())
                .build();
        return repository.save(foodItem);
    }

    @Override
    public List<FoodItemDTO> getAllItems() {
        return repository.findAll().stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public List<FoodItem> findByRestaurantId(Long restaurantId) {
        return repository.findByRestaurantId(restaurantId);
    }

    @Override
    public List<FoodItem> findByCategoryIgnoreCase(String category) {
        return repository.findByCategoryIgnoreCase(category);
    }

    @Override
    public List<FoodItem> findByVeg(Boolean veg) {
        return repository.findByVeg(veg);
    }

    @Override
    public List<FoodItem> findByRestaurantIdAndVeg(Long restaurantId, Boolean veg) {
        return repository.findByRestaurantIdAndVeg(restaurantId, veg);
    }

    @Override
    public FoodItemDTO UpdateItem(Long id, FoodItemDTO dto) {
        FoodItem foodItem = repository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        foodItem.setName(dto.getName());
        foodItem.setDescription(dto.getDescription());
        foodItem.setPrice(dto.getPrice());
        foodItem.setCategory(dto.getCategory());
        foodItem.setVeg(dto.getVeg());
        foodItem.setAvailable(dto.getAvailable());
        return convertToDTO(repository.save(foodItem));
    }

    @Override
    public String deleteItem(Long id) {
        repository.deleteById(id);
        return " Item Successfully deleted";
    }

}
