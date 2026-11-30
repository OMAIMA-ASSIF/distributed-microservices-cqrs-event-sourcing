package ma.exam.customer.query;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;
@RestController @RequestMapping("/api/customers")
public class CustomerQueryController {
 private final CustomerViewRepository repository;
 public CustomerQueryController(CustomerViewRepository repository){this.repository=repository;}
 @GetMapping public List<CustomerView> all(){return repository.findAll();}
 @GetMapping("/{id}") public ResponseEntity<CustomerView> byId(@PathVariable UUID id){return repository.findById(id).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());}
}
