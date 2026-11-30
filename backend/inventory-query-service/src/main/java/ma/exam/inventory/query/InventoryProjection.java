package ma.exam.inventory.query;
import ma.exam.contracts.DomainEvents.*; import org.axonframework.eventhandling.EventHandler; import org.axonframework.config.ProcessingGroup; import org.springframework.stereotype.Component;
@Component @ProcessingGroup("inventory-projection") public class InventoryProjection {
 private final CategoryViewRepository categories; private final ProductViewRepository products;
 public InventoryProjection(CategoryViewRepository categories,ProductViewRepository products){this.categories=categories;this.products=products;}
 @EventHandler public void on(CategoryCreatedEvent e){categories.save(new CategoryView(e.id(),e.name(),e.description()));}
 @EventHandler public void on(ProductCreatedEvent e){products.save(new ProductView(e.id(),e.name(),e.price(),e.stockQuantity(),e.status(),e.categoryId()));}
 @EventHandler public void on(ProductStockChangedEvent e){products.findById(e.id()).ifPresent(p->{p.updateStock(e.stockQuantity(),e.status());products.save(p);});}
 @EventHandler public void on(ProductStatusChangedEvent e){products.findById(e.id()).ifPresent(p->{p.updateStatus(e.status());products.save(p);});}
}
