package ma.exam.analytics;
import ma.exam.contracts.DomainEvents.AnalyticsWindowResult; import org.springframework.kafka.annotation.KafkaListener; import org.springframework.stereotype.Component;
import java.util.List; import java.util.concurrent.CopyOnWriteArrayList; import java.util.concurrent.atomic.AtomicReference;
@Component public class AnalyticsResultListener {
 private final AtomicReference<AnalyticsWindowResult> latest=new AtomicReference<>();
 private final List<AnalyticsWindowResult> history=new CopyOnWriteArrayList<>();
 @KafkaListener(topics="orders-analytics",groupId="analytics-rest-reader")
 public void on(AnalyticsWindowResult result){latest.set(result);history.add(result);if(history.size()>100)history.remove(0);}
 public AnalyticsWindowResult latest(){return latest.get();} public List<AnalyticsWindowResult> history(){return List.copyOf(history);}
}
