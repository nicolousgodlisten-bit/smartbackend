package com.smartshop.smartshopcafteria.Service;

import com.smartshop.smartshopcafteria.Entity.Product;
import com.smartshop.smartshopcafteria.Repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor

public class ProductService {
    private final ProductRepository productRepository;

    //post
    public Product addProduct(Product product){
        return productRepository.save(product);
    }
    //get
    public List<Product> getProduct(){
        return productRepository.findAll();
    }
    public Product getProduct(String productname){
        return (Product) productRepository.findByProductName(productname)
                .orElseThrow(()-> new RuntimeException("Product ya hilo jina haijapatikana" + productname));

    }
    //put
    public Product updateProduct(String productname , Product update){
        Product product = getProduct(productname);

        product.setProductPrice(update.getProductPrice());
        product.setProductName(update.getProductName());
        product.setProductQuantity(update.getProductQuantity());
    return productRepository.save(product);
    }
    //patch
    public Product patchProduct(String productname, Map<String, Object> update){
        Product product = getProduct(productname);

        update.forEach((key,value)->{
            switch (key){
                case "productname":
                    product.setProductName((String) value);

                case "price":
                    product.setProductPrice((Double) value);

                case "Quantity":
                    product.setProductQuantity((int) value);
            }
        });
        return productRepository.save(product);
    }
    //delete
    public void futaProduct(String productname){
        Product product = getProduct(productname);
        productRepository.delete(product);
    }
    
}
