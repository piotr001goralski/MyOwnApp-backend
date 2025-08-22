package kurs.programowania.webaplikacji.myownappbackend.controllers;

import jakarta.validation.Valid;
import kurs.programowania.webaplikacji.myownappbackend.models.records.CreateProductRequest;
import kurs.programowania.webaplikacji.myownappbackend.models.records.ProductResponse;
import kurs.programowania.webaplikacji.myownappbackend.models.records.UpdateProductRequest;
import kurs.programowania.webaplikacji.myownappbackend.security.dto.CustomUserDetails;
import kurs.programowania.webaplikacji.myownappbackend.services.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@AllArgsConstructor
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(@RequestBody @Valid CreateProductRequest productData, Authentication authentication) {
        CustomUserDetails user = (CustomUserDetails) authentication.getPrincipal();

        return ResponseEntity.ok(
            new ProductResponse(
                productService.createProduct(
                    productData.name(),
                    productData.description(),
                    productData.price(),
                    productData.forSale(),
                    user.getId()
                )
            )
        );
    }

    @GetMapping
    public ResponseEntity<List<ProductResponse>> getLoggedInUserProducts(Authentication authentication) {
        CustomUserDetails user = (CustomUserDetails) authentication.getPrincipal();

        return ResponseEntity.ok(
            productService.getUserProducts(user.getId()).stream().map(ProductResponse::new).toList()
        );
    }

    @GetMapping("/forSale")
    public ResponseEntity<List<ProductResponse>> getProductsForSale() {
        return ResponseEntity.ok(
            productService.getProductsForSale().stream().map(ProductResponse::new).toList()
        );
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> deleteProduct(@PathVariable String productId, Authentication authentication) {
        CustomUserDetails user = (CustomUserDetails) authentication.getPrincipal();

        productService.deleteProduct(productId, user.getId());

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{productId}")
    public ResponseEntity<Void> updateProduct(@PathVariable String productId, @RequestBody @Valid UpdateProductRequest productData, Authentication authentication) {
        CustomUserDetails user = (CustomUserDetails) authentication.getPrincipal();

        productService.updateProduct(productId, productData, user.getId());

        return ResponseEntity.noContent().build();
    }
}
