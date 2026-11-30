package ma.exam.inventory.query;
import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*; import java.util.List; import java.util.UUID;
@RestController public class InventoryQueryController {
 private final CategoryViewRepository categories; private final ProductViewRepository products;
 public InventoryQueryController(CategoryViewRepository c,ProductViewRepository p){categories=c;products=p;}
 @GetMapping("/api/categories") public List<CategoryView> categories(){return categories.findAll();}
 @GetMapping("/api/products") public List<ProductView> products(){return products.findAll();}
 @GetMapping("/api/products/{id}") public ResponseEntity<ProductView> product(@PathVariable UUID id){return products.findById(id).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());}
}
