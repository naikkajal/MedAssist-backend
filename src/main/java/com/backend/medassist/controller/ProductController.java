package com.backend.medassist.controller;

import com.backend.medassist.dto.response.GetProductByProductIdResponse;
import com.backend.medassist.model.Product;
import com.backend.medassist.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product/")
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProductByProductName(@RequestParam("productname") String productname) {
        return ResponseEntity.ok(productService.searchProductByProductName(productname));
    }

    @GetMapping("{productId}")
    public ResponseEntity<GetProductByProductIdResponse> getProductByProductId(@PathVariable String productId) {
        return ResponseEntity.ok(productService.getProductByProductId(productId));
    }
    

}
