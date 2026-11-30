package ma.exam.order.query;
import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*; import java.util.List; import java.util.UUID;
@RestController @RequestMapping("/api/orders") public class OrderQueryController {
 private final OrderViewRepository repository; public OrderQueryController(OrderViewRepository repository){this.repository=repository;}
 @GetMapping public List<OrderView> all(){return repository.findAll();}
 @GetMapping("/{id}") public ResponseEntity<OrderView> byId(@PathVariable UUID id){return repository.findById(id).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());}
}
