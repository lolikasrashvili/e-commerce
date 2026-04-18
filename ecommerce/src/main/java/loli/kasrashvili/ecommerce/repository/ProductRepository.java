package loli.kasrashvili.ecommerce.repository;

import loli.kasrashvili.ecommerce.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
