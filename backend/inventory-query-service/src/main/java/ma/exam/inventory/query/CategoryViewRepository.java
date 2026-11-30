package ma.exam.inventory.query;
import org.springframework.data.jpa.repository.JpaRepository; import java.util.UUID;
public interface CategoryViewRepository extends JpaRepository<CategoryView,UUID>{}
