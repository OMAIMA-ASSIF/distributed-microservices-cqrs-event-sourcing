package ma.exam.customer.command;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.UUID;
@RestController
@RequestMapping("/api/customers")
public class CustomerCommandController {
 private final CommandGateway gateway;
 public CustomerCommandController(CommandGateway gateway) { this.gateway=gateway; }
 public record CustomerRequest(String name, String address, String email, String phone) {}
 @PostMapping
 public ResponseEntity<UUID> create(@RequestBody CustomerRequest request) {
  UUID id=UUID.randomUUID();
  gateway.sendAndWait(new CustomerCommands.CreateCustomerCommand(id, request.name(), request.address(), request.email(), request.phone()));
  return ResponseEntity.created(URI.create("/api/customers/"+id)).body(id);
 }
 @PutMapping("/{id}")
 public ResponseEntity<Void> update(@PathVariable UUID id, @RequestBody CustomerRequest request) {
  gateway.sendAndWait(new CustomerCommands.UpdateCustomerCommand(id, request.name(), request.address(), request.email(), request.phone()));
  return ResponseEntity.noContent().build();
 }
}
