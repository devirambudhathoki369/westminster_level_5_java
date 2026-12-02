package uk.ac.westminster.products_api;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class InMemoryProductRepository implements ProductRepository {
    private final List<Product> products = new ArrayList<>();
    private Long nextId = 1L;

    public InMemoryProductRepository() {
        save(new DigitalProduct(null, "E-book", 9.99, "/dl/1", 4.2));
        save(new PhysicalProduct(null, "Monitor", 249.99, 5.4, "60x40"));
    }

    @Override
    public List<Product> findAll() {
        return products;
    }

    @Override
    public Optional<Product> findById(Long id) {
        return products.stream()
                .filter(p -> p.getId() != null && p.getId().equals(id))
                .findFirst();
    }

    @Override
    public Product save(Product product) {
        if (product.getId() == null) {
            product.setId(nextId++);
        } else {
            delete(product.getId());
        }
        products.add(product);
        return product;
    }

    @Override
    public void delete(Long id) {
        products.removeIf(p -> p.getId() != null && p.getId().equals(id));
    }
}
