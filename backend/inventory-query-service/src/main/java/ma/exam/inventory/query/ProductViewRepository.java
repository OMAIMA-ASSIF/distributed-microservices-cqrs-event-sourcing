package ma.exam.inventory.query;
import org.springframework.data.jpa.repository.JpaRepository; import java.util.UUID;
public interface ProductViewRepository extends JpaRepository<ProductView,UUID>{}
