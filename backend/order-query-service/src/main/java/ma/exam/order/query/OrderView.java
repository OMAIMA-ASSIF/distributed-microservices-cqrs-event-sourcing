package ma.exam.order.query;
import jakarta.persistence.*; import java.math.BigDecimal; import java.time.LocalDateTime; import java.util.*; import ma.exam.contracts.DomainEvents.OrderStatus;
@Entity @Table(name="order_view") public class OrderView {
 @Id private UUID id; private UUID customerId; private LocalDateTime orderDate; private LocalDateTime deliveryDate; private String deliveryAddress; @Enumerated(EnumType.STRING) private OrderStatus status; private BigDecimal totalAmount;
 @OneToMany(mappedBy="order",cascade=CascadeType.ALL,orphanRemoval=true,fetch=FetchType.EAGER) private List<OrderLineView> lines=new ArrayList<>();
 protected OrderView(){}
 public OrderView(UUID id,UUID customerId,LocalDateTime orderDate,LocalDateTime deliveryDate,String deliveryAddress,OrderStatus status,BigDecimal totalAmount){this.id=id;this.customerId=customerId;this.orderDate=orderDate;this.deliveryDate=deliveryDate;this.deliveryAddress=deliveryAddress;this.status=status;this.totalAmount=totalAmount;}
 public void addLine(OrderLineView line){line.setOrder(this);lines.add(line);} public void setStatus(OrderStatus s){status=s;}
 public UUID getId(){return id;} public UUID getCustomerId(){return customerId;} public LocalDateTime getOrderDate(){return orderDate;} public LocalDateTime getDeliveryDate(){return deliveryDate;} public String getDeliveryAddress(){return deliveryAddress;} public OrderStatus getStatus(){return status;} public BigDecimal getTotalAmount(){return totalAmount;} public List<OrderLineView> getLines(){return lines;}
}
