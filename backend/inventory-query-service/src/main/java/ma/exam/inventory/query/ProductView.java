package ma.exam.inventory.query;
import jakarta.persistence.*; import java.math.BigDecimal; import java.util.UUID; import ma.exam.contracts.DomainEvents.ProductStatus;
@Entity @Table(name="product_view") public class ProductView {
 @Id private UUID id; private String name; private BigDecimal price; private int stockQuantity; @Enumerated(EnumType.STRING) private ProductStatus status; private UUID categoryId; protected ProductView(){}
 public ProductView(UUID id,String name,BigDecimal price,int stockQuantity,ProductStatus status,UUID categoryId){this.id=id;this.name=name;this.price=price;this.stockQuantity=stockQuantity;this.status=status;this.categoryId=categoryId;}
 public UUID getId(){return id;} public String getName(){return name;} public BigDecimal getPrice(){return price;} public int getStockQuantity(){return stockQuantity;} public ProductStatus getStatus(){return status;} public UUID getCategoryId(){return categoryId;}
 public void updateStock(int q,ProductStatus s){stockQuantity=q;status=s;}
 public void updateStatus(ProductStatus s){status=s;}
}
