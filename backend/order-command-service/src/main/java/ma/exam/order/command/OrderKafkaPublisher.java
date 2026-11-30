package ma.exam.order.command;
import ma.exam.contracts.DomainEvents.OrderCreatedEvent; import ma.exam.contracts.DomainEvents.OrderCreatedKafkaMessage;
import org.axonframework.eventhandling.EventHandler; import org.axonframework.config.ProcessingGroup; import org.springframework.kafka.core.KafkaTemplate; import org.springframework.stereotype.Component;
@Component @ProcessingGroup("order-kafka-publisher") public class OrderKafkaPublisher {
 private final KafkaTemplate<String,OrderCreatedKafkaMessage> kafka;
 public OrderKafkaPublisher(KafkaTemplate<String,OrderCreatedKafkaMessage> kafka){this.kafka=kafka;}
 @EventHandler public void on(OrderCreatedEvent e){kafka.send("orders-created",e.id().toString(),new OrderCreatedKafkaMessage(e.id(),e.totalAmount(),e.orderDate()));}
}
