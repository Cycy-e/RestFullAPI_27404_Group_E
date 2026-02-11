package com.example.question3_menu_api.controller.menu;

import com.example.question3_menu_api.model.menu.MenuItem;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    private List<MenuItem> menuItems = new ArrayList<>();

    public MenuController() {

        menuItems.add(new MenuItem(1L,"Spring Rolls","Crispy rolls",5.0,"Appetizer",true));
        menuItems.add(new MenuItem(2L,"Chicken Wings","Spicy wings",7.5,"Appetizer",true));
        menuItems.add(new MenuItem(3L,"Beef Burger","Grilled beef burger",12.0,"Main Course",true));
        menuItems.add(new MenuItem(4L,"Pizza","Cheese pizza",15.0,"Main Course",false));
        menuItems.add(new MenuItem(5L,"Pasta","Creamy pasta",11.0,"Main Course",true));
        menuItems.add(new MenuItem(6L,"Ice Cream","Vanilla ice cream",4.0,"Dessert",true));
        menuItems.add(new MenuItem(7L,"Chocolate Cake","Chocolate dessert",6.5,"Dessert",true));
        menuItems.add(new MenuItem(8L,"Coke","Soft drink",2.0,"Beverage",true));
    }

    @GetMapping
    public ResponseEntity<List<MenuItem>> getAllMenuItems() {
        return ResponseEntity.ok(menuItems);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MenuItem> getMenuItemById(@PathVariable Long id) {
        for(MenuItem item : menuItems) {
            if(item.getId().equals(id)) {
                return ResponseEntity.ok(item);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<MenuItem>> getByCategory(@PathVariable String category) {
        List<MenuItem> result = new ArrayList<>();
        for(MenuItem item : menuItems) {
            if(item.getCategory().equalsIgnoreCase(category)) {
                result.add(item);
            }
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/available")
    public ResponseEntity<List<MenuItem>> getAvailableItems(@RequestParam boolean available) {
        List<MenuItem> result = new ArrayList<>();
        for(MenuItem item : menuItems) {
            if(item.isAvailable() == available) {
                result.add(item);
            }
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/search")
    public ResponseEntity<List<MenuItem>> searchByName(@RequestParam String name) {
        List<MenuItem> result = new ArrayList<>();
        for(MenuItem item : menuItems) {
            if(item.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(item);
            }
        }
        return ResponseEntity.ok(result);
    }

    @PostMapping
    public ResponseEntity<MenuItem> addMenuItem(@RequestBody MenuItem item) {
        menuItems.add(item);
        return ResponseEntity.status(201).body(item);
    }

    @PutMapping("/{id}/availability")
    public ResponseEntity<MenuItem> toggleAvailability(@PathVariable Long id) {
        for(MenuItem item : menuItems) {
            if(item.getId().equals(id)) {
                item.setAvailable(!item.isAvailable());
                return ResponseEntity.ok(item);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMenuItem(@PathVariable Long id) {
        for(MenuItem item : menuItems) {
            if(item.getId().equals(id)) {
                menuItems.remove(item);
                return ResponseEntity.noContent().build();
            }
        }
        return ResponseEntity.notFound().build();
    }
}
