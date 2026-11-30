package ma.exam.inventory.command;
import ma.exam.contracts.DomainEvents.*;
import org.axonframework.commandhandling.CommandHandler; import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier; import org.axonframework.spring.stereotype.Aggregate;
import java.math.BigDecimal; import java.util.UUID; import static org.axonframework.modelling.command.AggregateLifecycle.apply;
@Aggregate public class ProductAggregate {
 @AggregateIdentifier private UUID id; private String name; private BigDecimal price; private int stockQuantity; private ProductStatus status; private UUID categoryId;
 protected ProductAggregate() {}
 @CommandHandler public ProductAggregate(InventoryCommands.CreateProductCommand c){if(c.price()==null||c.price().signum()<0||c.stockQuantity()<0)throw new IllegalArgumentException("Invalid price or stock");ProductStatus s=c.stockQuantity()==0?ProductStatus.OUT_OF_STOCK:ProductStatus.AVAILABLE;apply(new ProductCreatedEvent(c.id(),c.name(),c.price(),c.stockQuantity(),s,c.categoryId()));}
 @CommandHandler public void handle(InventoryCommands.ChangeStockCommand c){if(c.stockQuantity()<0)throw new IllegalArgumentException("Stock cannot be negative");ProductStatus s=c.stockQuantity()==0?ProductStatus.OUT_OF_STOCK:ProductStatus.AVAILABLE;apply(new ProductStockChangedEvent(c.id(),c.stockQuantity(),s));}
 @CommandHandler public void handle(InventoryCommands.ChangeProductStatusCommand c){
  if(c.status()==null)throw new IllegalArgumentException("Product status is required");
  if(c.status()==ProductStatus.AVAILABLE && stockQuantity==0)throw new IllegalStateException("A product with zero stock cannot be AVAILABLE");
  if(c.status()==ProductStatus.OUT_OF_STOCK && stockQuantity>0)throw new IllegalStateException("A product with positive stock cannot be OUT_OF_STOCK");
  apply(new ProductStatusChangedEvent(c.id(),c.status()));
 }
 @EventSourcingHandler public void on(ProductCreatedEvent e){id=e.id();name=e.name();price=e.price();stockQuantity=e.stockQuantity();status=e.status();categoryId=e.categoryId();}
 @EventSourcingHandler public void on(ProductStockChangedEvent e){stockQuantity=e.stockQuantity();status=e.status();}
 @EventSourcingHandler public void on(ProductStatusChangedEvent e){status=e.status();}
}
