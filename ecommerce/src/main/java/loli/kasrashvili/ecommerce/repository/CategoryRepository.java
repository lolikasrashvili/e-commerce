package loli.kasrashvili.ecommerce.repository;

import loli.kasrashvili.ecommerce.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
