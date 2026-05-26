package guvi.com.example.product_catalog.repository;

import guvi.com.example.product_catalog.model.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
}
