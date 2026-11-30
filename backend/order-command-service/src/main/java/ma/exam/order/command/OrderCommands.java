package ma.exam.order.command;
import org.axonframework.modelling.command.TargetAggregateIdentifier; import java.time.LocalDateTime; import java.util.List; import java.util.UUID; import ma.exam.contracts.DomainEvents.OrderLineData;
public final class OrderCommands {
 private OrderCommands() {}
 public record CreateOrderCommand(@TargetAggregateIdentifier UUID id,UUID customerId,LocalDateTime orderDate,LocalDateTime deliveryDate,String deliveryAddress,List<OrderLineData> lines) {}
 public record ActivateOrderCommand(@TargetAggregateIdentifier UUID id) {}
 public record AbandonOrderCommand(@TargetAggregateIdentifier UUID id) {}
 public record StartPreparationCommand(@TargetAggregateIdentifier UUID id) {}
 public record ShipOrderCommand(@TargetAggregateIdentifier UUID id) {}
 public record DeliverOrderCommand(@TargetAggregateIdentifier UUID id) {}
}
