package sakurabudget.crud.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sakurabudget.crud.model.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}
