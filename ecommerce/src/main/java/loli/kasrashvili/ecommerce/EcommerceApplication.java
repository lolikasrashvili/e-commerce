package loli.kasrashvili.ecommerce;

import loli.kasrashvili.ecommerce.entity.Category;
import loli.kasrashvili.ecommerce.entity.Product;
import loli.kasrashvili.ecommerce.repository.CategoryRepository;
import loli.kasrashvili.ecommerce.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class EcommerceApplication {

    public static void main(String[] args) {
        SpringApplication.run(EcommerceApplication.class, args);
    }

    @Bean
    CommandLineRunner seedData(CategoryRepository categoryRepository, ProductRepository productRepository) {
        return args -> {
            if (categoryRepository.count() == 0) {
                Category electronics = new Category();
                electronics.setName("Electronics");
                categoryRepository.save(electronics);

                Category fashion = new Category();
                fashion.setName("Fashion");
                categoryRepository.save(fashion);

                if (productRepository.count() == 0) {
                    Product p1 = new Product();
                    p1.setName("Wireless Headphones");
                    p1.setPrice(199.99);
                    p1.setImageName("headphone.jpg");
                    p1.setCategory(electronics);
                    productRepository.save(p1);

                    Product p2 = new Product();
                    p2.setName("Classic T-Shirt");
                    p2.setPrice(39.99);
                    p2.setImageName("t-shirt.jpg");
                    p2.setCategory(fashion);
                    productRepository.save(p2);
                }
            }
        };
    }
}
