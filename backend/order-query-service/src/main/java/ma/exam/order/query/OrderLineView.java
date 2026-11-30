package ma.exam.order.query;
import jakarta.persistence.*; import com.fasterxml.jackson.annotation.JsonIgnore; import java.math.BigDecimal; import java.util.UUID;
@Entity @Table(name="order_line_view") public class OrderLineView {
 @Id private UUID id; private UUID productId; private int quantity; private BigDecimal unitPrice; private BigDecimal discount;
 @JsonIgnore @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="order_id") private OrderView order;
 protected OrderLineView(){}
 public OrderLineView(UUID id,UUID productId,int quantity,BigDecimal unitPrice,BigDecimal discount){this.id=id;this.productId=productId;this.quantity=quantity;this.unitPrice=unitPrice;this.discount=discount;}
 void setOrder(OrderView order){this.order=order;}
 public UUID getId(){return id;} public UUID getProductId(){return productId;} public int getQuantity(){return quantity;} public BigDecimal getUnitPrice(){return unitPrice;} public BigDecimal getDiscount(){return discount;}
}
