package ma.exam.customer.query;
import ma.exam.contracts.DomainEvents.CustomerCreatedEvent;
import ma.exam.contracts.DomainEvents.CustomerUpdatedEvent;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.config.ProcessingGroup;
import org.springframework.stereotype.Component;
@Component
@ProcessingGroup("customer-projection")
public class CustomerProjection {
 private final CustomerViewRepository repository;
 public CustomerProjection(CustomerViewRepository repository){this.repository=repository;}
 @EventHandler public void on(CustomerCreatedEvent event){repository.save(new CustomerView(event.id(),event.name(),event.address(),event.email(),event.phone()));}
 @EventHandler public void on(CustomerUpdatedEvent event){repository.findById(event.id()).ifPresent(view->{view.update(event.name(),event.address(),event.email(),event.phone());repository.save(view);});}
}
