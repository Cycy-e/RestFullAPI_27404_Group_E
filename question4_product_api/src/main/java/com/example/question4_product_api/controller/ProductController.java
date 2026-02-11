package com.example.question4_product_api.controller;

import com.example.question4_product_api.model.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private List<Product> products = new ArrayList<>();

    public ProductController() {

        products.add(new Product(1L,"Laptop","Gaming laptop",1200.0,"Electronics",5,"Dell"));
        products.add(new Product(2L,"Phone","Smartphone",800.0,"Electronics",10,"Samsung"));
        products.add(new Product(3L,"Headphones","Wireless headphones",150.0,"Accessories",0,"Sony"));
        products.add(new Product(4L,"Keyboard","Mechanical keyboard",100.0,"Accessories",7,"Logitech"));
        products.add(new Product(5L,"Mouse","Gaming mouse",60.0,"Accessories",15,"Razer"));
        products.add(new Product(6L,"Monitor","24 inch monitor",250.0,"Electronics",3,"HP"));
        products.add(new Product(7L,"Tablet","Android tablet",300.0,"Electronics",8,"Samsung"));
        products.add(new Product(8L,"Printer","Laser printer",200.0,"Office",4,"Canon"));
        products.add(new Product(9L,"Desk","Office desk",180.0,"Furniture",6,"Ikea"));
        products.add(new Product(10L,"Chair","Office chair",130.0,"Furniture",2,"Ikea"));
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts(
            @RequestParam(defaultValue="0") int page,
            @RequestParam(defaultValue="10") int limit) {

        int start = page * limit;
        int end = Math.min(start + limit, products.size());

        if(start > products.size())
            return ResponseEntity.ok(new ArrayList<>());

        return ResponseEntity.ok(products.subList(start,end));
    }

    @GetMapping("/{productId}")
    public ResponseEntity<Product> getProduct(@PathVariable Long productId) {
        for(Product p:products) {
            if(p.getProductId().equals(productId))
                return ResponseEntity.ok(p);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> getByCategory(@PathVariable String category){
        List<Product> result=new ArrayList<>();
        for(Product p:products)
            if(p.getCategory().equalsIgnoreCase(category))
                result.add(p);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/brand/{brand}")
    public ResponseEntity<List<Product>> getByBrand(@PathVariable String brand){
        List<Product> result=new ArrayList<>();
        for(Product p:products)
            if(p.getBrand().equalsIgnoreCase(brand))
                result.add(p);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Product>> search(@RequestParam String keyword){
        List<Product> result=new ArrayList<>();
        for(Product p:products)
            if(p.getName().toLowerCase().contains(keyword.toLowerCase())
            ||p.getDescription().toLowerCase().contains(keyword.toLowerCase()))
                result.add(p);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/price-range")
    public ResponseEntity<List<Product>> priceRange(@RequestParam Double min,
                                                    @RequestParam Double max){
        List<Product> result=new ArrayList<>();
        for(Product p:products)
            if(p.getPrice()>=min && p.getPrice()<=max)
                result.add(p);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/in-stock")
    public ResponseEntity<List<Product>> inStock(){
        List<Product> result=new ArrayList<>();
        for(Product p:products)
            if(p.getStockQuantity()>0)
                result.add(p);
        return ResponseEntity.ok(result);
    }

    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product){
        products.add(product);
        return ResponseEntity.status(201).body(product);
    }

    @PutMapping("/{productId}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long productId,
                                                 @RequestBody Product updated){
        for(Product p:products){
            if(p.getProductId().equals(productId)){
                p.setName(updated.getName());
                p.setDescription(updated.getDescription());
                p.setPrice(updated.getPrice());
                p.setCategory(updated.getCategory());
                p.setStockQuantity(updated.getStockQuantity());
                p.setBrand(updated.getBrand());
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{productId}/stock")
    public ResponseEntity<Product> updateStock(@PathVariable Long productId,
                                               @RequestParam int quantity){
        for(Product p:products){
            if(p.getProductId().equals(productId)){
                p.setStockQuantity(quantity);
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long productId){
        for(Product p:products){
            if(p.getProductId().equals(productId)){
                products.remove(p);
                return ResponseEntity.noContent().build();
            }
        }
        return ResponseEntity.notFound().build();
    }
}
