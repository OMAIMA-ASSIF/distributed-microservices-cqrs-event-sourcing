package ma.exam.order.command;
import ma.exam.contracts.DomainEvents.*; import org.axonframework.commandhandling.CommandHandler; import org.axonframework.eventsourcing.EventSourcingHandler; import org.axonframework.modelling.command.AggregateIdentifier; import org.axonframework.spring.stereotype.Aggregate;
import java.math.BigDecimal; import java.util.List; import java.util.UUID; import static org.axonframework.modelling.command.AggregateLifecycle.apply;
@Aggregate public class OrderAggregate {
 @AggregateIdentifier private UUID id; private UUID customerId; private OrderStatus status; private List<OrderLineData> lines;
 protected OrderAggregate() {}
 @CommandHandler public OrderAggregate(OrderCommands.CreateOrderCommand c){
  if(c.customerId()==null||c.lines()==null||c.lines().isEmpty())throw new IllegalArgumentException("Customer and at least one order line are required");
  List<OrderLineData> normalized=c.lines().stream().map(l->new OrderLineData(l.id()==null?UUID.randomUUID():l.id(),l.productId(),l.quantity(),l.unitPrice(),l.discount()==null?BigDecimal.ZERO:l.discount())).toList();
  for(OrderLineData l:normalized){if(l.productId()==null||l.quantity()<=0||l.unitPrice()==null||l.unitPrice().signum()<0)throw new IllegalArgumentException("Invalid order line"); if(l.discount().signum()<0||l.discount().compareTo(l.unitPrice().multiply(BigDecimal.valueOf(l.quantity())))>0)throw new IllegalArgumentException("Invalid discount");}
  BigDecimal total=normalized.stream().map(OrderLineData::subtotal).reduce(BigDecimal.ZERO,BigDecimal::add);
  apply(new OrderCreatedEvent(c.id(),c.customerId(),c.orderDate(),c.deliveryDate(),c.deliveryAddress(),List.copyOf(normalized),total));
 }
 @CommandHandler public void handle(OrderCommands.ActivateOrderCommand c){require(OrderStatus.CREATED);apply(new OrderActivatedEvent(id));}
 @CommandHandler public void handle(OrderCommands.AbandonOrderCommand c){if(status==OrderStatus.SHIPPED||status==OrderStatus.DELIVERED)throw new IllegalStateException("A shipped/delivered order cannot be abandoned");if(status==OrderStatus.ABANDONED)throw new IllegalStateException("Already abandoned");apply(new OrderAbandonedEvent(id));}
 @CommandHandler public void handle(OrderCommands.StartPreparationCommand c){require(OrderStatus.ACTIVATED);apply(new OrderPreparationStartedEvent(id));}
 @CommandHandler public void handle(OrderCommands.ShipOrderCommand c){require(OrderStatus.IN_PREPARATION);apply(new OrderShippedEvent(id));}
 @CommandHandler public void handle(OrderCommands.DeliverOrderCommand c){require(OrderStatus.SHIPPED);apply(new OrderDeliveredEvent(id));}
 private void require(OrderStatus expected){if(status!=expected)throw new IllegalStateException("Invalid order state. Expected "+expected+" but was "+status);}
 @EventSourcingHandler public void on(OrderCreatedEvent e){id=e.id();customerId=e.customerId();status=OrderStatus.CREATED;lines=e.lines();}
 @EventSourcingHandler public void on(OrderActivatedEvent e){status=OrderStatus.ACTIVATED;}
 @EventSourcingHandler public void on(OrderAbandonedEvent e){status=OrderStatus.ABANDONED;}
 @EventSourcingHandler public void on(OrderPreparationStartedEvent e){status=OrderStatus.IN_PREPARATION;}
 @EventSourcingHandler public void on(OrderShippedEvent e){status=OrderStatus.SHIPPED;}
 @EventSourcingHandler public void on(OrderDeliveredEvent e){status=OrderStatus.DELIVERED;}
}
