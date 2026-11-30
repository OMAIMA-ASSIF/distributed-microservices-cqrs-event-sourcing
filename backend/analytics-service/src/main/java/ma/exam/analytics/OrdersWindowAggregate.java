package ma.exam.analytics;
import java.math.BigDecimal;
/** Objet sérialisable utilisé comme valeur d'agrégation persistée par Kafka Streams. */
public class OrdersWindowAggregate {
 private long orderCount; private BigDecimal totalAmount=BigDecimal.ZERO;
 public OrdersWindowAggregate(){}
 public long getOrderCount(){return orderCount;} public void setOrderCount(long n){orderCount=n;}
 public BigDecimal getTotalAmount(){return totalAmount;} public void setTotalAmount(BigDecimal v){totalAmount=v;}
 public OrdersWindowAggregate add(BigDecimal amount){orderCount++;totalAmount=totalAmount.add(amount==null?BigDecimal.ZERO:amount);return this;}
}
