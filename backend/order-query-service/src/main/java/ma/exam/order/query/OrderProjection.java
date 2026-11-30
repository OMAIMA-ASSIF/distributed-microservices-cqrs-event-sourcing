package ma.exam.order.query;
import ma.exam.contracts.DomainEvents.*; import org.axonframework.eventhandling.EventHandler; import org.axonframework.config.ProcessingGroup; import org.springframework.stereotype.Component;
@Component @ProcessingGroup("order-projection") public class OrderProjection {
 private final OrderViewRepository repository; public OrderProjection(OrderViewRepository repository){this.repository=repository;}
 @EventHandler public void on(OrderCreatedEvent e){OrderView v=new OrderView(e.id(),e.customerId(),e.orderDate(),e.deliveryDate(),e.deliveryAddress(),OrderStatus.CREATED,e.totalAmount());for(OrderLineData l:e.lines())v.addLine(new OrderLineView(l.id()==null?java.util.UUID.randomUUID():l.id(),l.productId(),l.quantity(),l.unitPrice(),l.discount()));repository.save(v);}
 @EventHandler public void on(OrderActivatedEvent e){update(e.id(),OrderStatus.ACTIVATED);}
 @EventHandler public void on(OrderAbandonedEvent e){update(e.id(),OrderStatus.ABANDONED);}
 @EventHandler public void on(OrderPreparationStartedEvent e){update(e.id(),OrderStatus.IN_PREPARATION);}
 @EventHandler public void on(OrderShippedEvent e){update(e.id(),OrderStatus.SHIPPED);}
 @EventHandler public void on(OrderDeliveredEvent e){update(e.id(),OrderStatus.DELIVERED);}
 private void update(java.util.UUID id,OrderStatus s){repository.findById(id).ifPresent(v->{v.setStatus(s);repository.save(v);});}
}
