package Product.PRODUCTAPI.SERVICE;

import Product.PRODUCTAPI.MODEL.Product;
import Product.PRODUCTAPI.REPOSITORY.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private  ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }
    public Product Add( Product product){
        return repo.save(product);
    }
    public List<Product> get(){
        return repo.findAll();
    }
    public boolean match(String  rawPassword,String dbpassword){
        return rawPassword.equals(dbpassword);
    }


}
