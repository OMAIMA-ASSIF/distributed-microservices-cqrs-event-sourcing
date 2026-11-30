package ma.exam.customer.query;
import jakarta.persistence.*;
import java.util.UUID;
@Entity @Table(name="customer_view")
public class CustomerView {
 @Id private UUID id;
 private String name; private String address; private String email; private String phone;
 protected CustomerView() {}
 public CustomerView(UUID id,String name,String address,String email,String phone){this.id=id;this.name=name;this.address=address;this.email=email;this.phone=phone;}
 public UUID getId(){return id;} public String getName(){return name;} public String getAddress(){return address;} public String getEmail(){return email;} public String getPhone(){return phone;}
 public void update(String name,String address,String email,String phone){this.name=name;this.address=address;this.email=email;this.phone=phone;}
}
