package ma.exam.inventory.command;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
import java.math.BigDecimal; import java.util.UUID;
import ma.exam.contracts.DomainEvents.ProductStatus;
public final class InventoryCommands {
 private InventoryCommands() {}
 public record CreateCategoryCommand(@TargetAggregateIdentifier UUID id,String name,String description) {}
 public record CreateProductCommand(@TargetAggregateIdentifier UUID id,String name,BigDecimal price,int stockQuantity,UUID categoryId) {}
 public record ChangeStockCommand(@TargetAggregateIdentifier UUID id,int stockQuantity) {}
 public record ChangeProductStatusCommand(@TargetAggregateIdentifier UUID id,ProductStatus status) {}
}
