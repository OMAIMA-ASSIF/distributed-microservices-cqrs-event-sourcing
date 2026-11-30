package ma.exam.order.command;
import ma.exam.contracts.DomainEvents.OrderLineData; import org.axonframework.commandhandling.gateway.CommandGateway; import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime; import java.net.URI; import java.util.List; import java.util.UUID;
@RestController @RequestMapping("/api/orders") public class OrderCommandController {
 private final CommandGateway gateway; public OrderCommandController(CommandGateway gateway){this.gateway=gateway;}
 public record CreateOrderRequest(UUID customerId,LocalDateTime deliveryDate,String deliveryAddress,List<OrderLineData> lines) {}
 @PostMapping public ResponseEntity<UUID> create(@RequestBody CreateOrderRequest r){UUID id=UUID.randomUUID();gateway.sendAndWait(new OrderCommands.CreateOrderCommand(id,r.customerId(),LocalDateTime.now(),r.deliveryDate(),r.deliveryAddress(),r.lines()));return ResponseEntity.created(URI.create("/api/orders/"+id)).body(id);}
 @PostMapping("/{id}/activate") public ResponseEntity<Void> activate(@PathVariable UUID id){gateway.sendAndWait(new OrderCommands.ActivateOrderCommand(id));return ResponseEntity.accepted().build();}
 @PostMapping("/{id}/abandon") public ResponseEntity<Void> abandon(@PathVariable UUID id){gateway.sendAndWait(new OrderCommands.AbandonOrderCommand(id));return ResponseEntity.accepted().build();}
 @PostMapping("/{id}/prepare") public ResponseEntity<Void> prepare(@PathVariable UUID id){gateway.sendAndWait(new OrderCommands.StartPreparationCommand(id));return ResponseEntity.accepted().build();}
 @PostMapping("/{id}/ship") public ResponseEntity<Void> ship(@PathVariable UUID id){gateway.sendAndWait(new OrderCommands.ShipOrderCommand(id));return ResponseEntity.accepted().build();}
 @PostMapping("/{id}/deliver") public ResponseEntity<Void> deliver(@PathVariable UUID id){gateway.sendAndWait(new OrderCommands.DeliverOrderCommand(id));return ResponseEntity.accepted().build();}
}
