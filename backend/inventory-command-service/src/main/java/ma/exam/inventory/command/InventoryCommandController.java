package ma.exam.inventory.command;
import org.axonframework.commandhandling.gateway.CommandGateway; import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal; import java.net.URI; import java.util.UUID;
@RestController public class InventoryCommandController {
 private final CommandGateway gateway; public InventoryCommandController(CommandGateway gateway){this.gateway=gateway;}
 public record CategoryRequest(String name,String description) {}
 public record ProductRequest(String name,BigDecimal price,int stockQuantity,UUID categoryId) {}
 public record StockRequest(int stockQuantity) {}
 public record StatusRequest(ma.exam.contracts.DomainEvents.ProductStatus status) {}
 @PostMapping("/api/categories") public ResponseEntity<UUID> createCategory(@RequestBody CategoryRequest r){UUID id=UUID.randomUUID();gateway.sendAndWait(new InventoryCommands.CreateCategoryCommand(id,r.name(),r.description()));return ResponseEntity.created(URI.create("/api/categories/"+id)).body(id);}
 @PostMapping("/api/products") public ResponseEntity<UUID> createProduct(@RequestBody ProductRequest r){UUID id=UUID.randomUUID();gateway.sendAndWait(new InventoryCommands.CreateProductCommand(id,r.name(),r.price(),r.stockQuantity(),r.categoryId()));return ResponseEntity.created(URI.create("/api/products/"+id)).body(id);}
 @PatchMapping("/api/products/{id}/stock") public ResponseEntity<Void> changeStock(@PathVariable UUID id,@RequestBody StockRequest r){gateway.sendAndWait(new InventoryCommands.ChangeStockCommand(id,r.stockQuantity()));return ResponseEntity.noContent().build();}
 @PatchMapping("/api/products/{id}/status") public ResponseEntity<Void> changeStatus(@PathVariable UUID id,@RequestBody StatusRequest r){gateway.sendAndWait(new InventoryCommands.ChangeProductStatusCommand(id,r.status()));return ResponseEntity.noContent().build();}
}
