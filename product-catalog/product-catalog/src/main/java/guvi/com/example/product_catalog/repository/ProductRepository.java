package guvi.com.example.product_catalog.repository;

import guvi.com.example.product_catalog.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    // Custom method to fetch all products of a specific category
    List<Product> findByCategory(String category);
}
