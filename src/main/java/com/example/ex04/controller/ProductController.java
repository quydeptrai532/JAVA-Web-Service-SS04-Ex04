package com.example.ex04.controller;

import com.example.ex04.model.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1")
public class ProductController {
    List<Product> productList=new ArrayList<>();
    public ProductController(){
        productList.add(new Product("P001", "Bàn phím cơ", 50));
        productList.add(new Product("P002", "Chuột không dây", 120));
    }
    @PutMapping("/{productId}")
    public ResponseEntity<?> updateProduct(
            @PathVariable String productId,
            @RequestBody Product updatedProduct) {

        Optional<Product> existingProduct = productList.stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst();
        if (!existingProduct.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Lỗi: Không tìm thấy sản phẩm có ID là " + productId);
        }
        Product productToUpdate = existingProduct.get();
        productToUpdate.setName(updatedProduct.getName());
        productToUpdate.setQuantity(updatedProduct.getQuantity());
        return ResponseEntity.ok(productToUpdate);
    }
    @DeleteMapping("/{productId}")
    public ResponseEntity<?> deleteProduct(@PathVariable String productId) {
        boolean isRemoved = productList.removeIf(p -> p.getProductId().equals(productId));
        if (!isRemoved) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Lỗi: Không thể xóa! Không tìm thấy sản phẩm có ID là " + productId);
        }
        return ResponseEntity.ok("Thành công: Sản phẩm " + productId + " đã được xóa khỏi hệ thống.");
    }
}
