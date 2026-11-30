package ma.exam.customer.command;
import ma.exam.contracts.DomainEvents.CustomerCreatedEvent;
import ma.exam.contracts.DomainEvents.CustomerUpdatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;
import static org.axonframework.modelling.command.AggregateLifecycle.apply;
import java.util.UUID;
@Aggregate
public class CustomerAggregate {
 @AggregateIdentifier private UUID id;
 private String name;
 private String address;
 private String email;
 private String phone;
 protected CustomerAggregate() {}
 @CommandHandler
 public CustomerAggregate(CustomerCommands.CreateCustomerCommand command) {
  if (command.name()==null || command.name().isBlank()) throw new IllegalArgumentException("Customer name is required");
  apply(new CustomerCreatedEvent(command.id(), command.name(), command.address(), command.email(), command.phone()));
 }
 @CommandHandler
 public void handle(CustomerCommands.UpdateCustomerCommand command) {
  if (id==null) throw new IllegalStateException("Customer does not exist");
  apply(new CustomerUpdatedEvent(command.id(), command.name(), command.address(), command.email(), command.phone()));
 }
 @EventSourcingHandler
 public void on(CustomerCreatedEvent event) { id=event.id(); name=event.name(); address=event.address(); email=event.email(); phone=event.phone(); }
 @EventSourcingHandler
 public void on(CustomerUpdatedEvent event) { name=event.name(); address=event.address(); email=event.email(); phone=event.phone(); }
}
