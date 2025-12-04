package swiggy_restaurant_menu.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import swiggy_restaurant_menu.menuItemDTO.FoodItemDTO;
import swiggy_restaurant_menu.model.FoodItem;
import swiggy_restaurant_menu.service.MenuService;

import java.util.List;

@RestController
public class Controller {
    @Autowired
    private final MenuService service;

    public Controller(MenuService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public ResponseEntity<FoodItem> addItem(@RequestBody FoodItemDTO dto){
        return ResponseEntity.ok(service.addItem(dto));
    }
    @GetMapping("/get_id")
    public ResponseEntity<List<FoodItem>>getByRestaurantId(@RequestParam Long restaurantId){
        return ResponseEntity.ok(service.findByRestaurantId(restaurantId));
    }
    @GetMapping("/get")
    public ResponseEntity<List<FoodItemDTO>> getAllItem(){
        return ResponseEntity.ok(service.getAllItems());
    }
    @GetMapping("/get_category")
    public ResponseEntity<List<FoodItem>>findByCategory(String category){
        return ResponseEntity.ok(service.findByCategoryIgnoreCase(category));
    }
    @GetMapping("/veg_rId")
    public ResponseEntity<List<FoodItem>>findByRestaurantIdAndVeg(Long restaurantId,Boolean veg){
        return ResponseEntity.ok(service.findByRestaurantIdAndVeg(restaurantId,veg));
    }
    @GetMapping("/veg")
    public ResponseEntity<List<FoodItem>>FindByVeg(Boolean veg){
        return ResponseEntity.ok(service.findByVeg(veg));
    }
    @PatchMapping("/update")
    public ResponseEntity<FoodItemDTO> updateItem(@RequestParam Long id, @RequestBody FoodItemDTO dto){
        return ResponseEntity.ok(service.UpdateItem(id,dto));
    }
    @DeleteMapping("/delete")
    public ResponseEntity<String>deleteItem(@RequestParam Long id){
        return ResponseEntity.ok(service.deleteItem(id));
    }
}
