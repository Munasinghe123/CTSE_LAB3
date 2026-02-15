


import com.sliit.productService.models.Product;
import com.sliit.productService.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class productService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product create(Product product) {
        return repository.save(product);
    }

    public List<Product> getAll() {
        return repository.findAll();
    }

    public Product getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}