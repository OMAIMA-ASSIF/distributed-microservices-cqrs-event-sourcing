package ma.exam.inventory.command;
import ma.exam.contracts.DomainEvents.CategoryCreatedEvent;
import org.axonframework.commandhandling.CommandHandler; import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier; import org.axonframework.spring.stereotype.Aggregate;
import java.util.UUID; import static org.axonframework.modelling.command.AggregateLifecycle.apply;
@Aggregate public class CategoryAggregate {
 @AggregateIdentifier private UUID id; private String name; private String description;
 protected CategoryAggregate() {}
 @CommandHandler public CategoryAggregate(InventoryCommands.CreateCategoryCommand c){if(c.name()==null||c.name().isBlank())throw new IllegalArgumentException("Category name is required");apply(new CategoryCreatedEvent(c.id(),c.name(),c.description()));}
 @EventSourcingHandler public void on(CategoryCreatedEvent e){id=e.id();name=e.name();description=e.description();}
}
