package com.backend.medassist.service;

import com.backend.medassist.dto.response.GetProductByProductIdResponse;
import com.backend.medassist.exceptions.ProductNotFoundException;
import com.backend.medassist.model.Product;
import com.backend.medassist.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public List<Product> searchProductByProductName(String productName) {
        try {
            List<Product> products = productRepository.findByProductnameContaining(productName);
            if (products.isEmpty()) {
                throw new ProductNotFoundException("No products found with the given product name");
            }
            return products.stream()
                    .map(product -> {
                        Product product1 = new Product();
                        product1.setProductid(product.getProductid());
                        product1.setProductname(product.getProductname());
                        product1.setUses(product.getUses());
                        product1.setSideeffects(product.getSideeffects());
                        product1.setImageurl(product.getImageurl());
                        product1.setManufacturer(product.getManufacturer());
                        return product1;
                    }).collect(Collectors.toList());

        } catch (ProductNotFoundException e) {
            throw e;
        }
    }

    public GetProductByProductIdResponse getProductByProductId(String productId) {
        try {
            Product product = productRepository.findById(productId).orElseThrow(() -> new ProductNotFoundException("Product not found with ID: " + productId));

            return new GetProductByProductIdResponse(
                    product.getProductname(),
                    product.getUses(),
                    product.getSideeffects(),
                    product.getImageurl(),
                    product.getManufacturer()
            );
        }
        catch (ProductNotFoundException e) {
            throw e;
        }
    }
}
