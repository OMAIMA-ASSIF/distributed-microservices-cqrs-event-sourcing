package ma.exam.analytics;
import ma.exam.contracts.DomainEvents.AnalyticsWindowResult; import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/analytics/orders") public class AnalyticsController {
 private final AnalyticsResultListener listener; public AnalyticsController(AnalyticsResultListener listener){this.listener=listener;}
 @GetMapping public ResponseEntity<AnalyticsWindowResult> latest(){AnalyticsWindowResult result=listener.latest();return result==null?ResponseEntity.noContent().build():ResponseEntity.ok(result);}
 @GetMapping("/history") public List<AnalyticsWindowResult> history(){return listener.history();}
}
