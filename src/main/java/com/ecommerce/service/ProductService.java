package com.ecommerce.service;

import com.ecommerce.dto.Product.ProductCreateRequest;
import com.ecommerce.dto.Product.ProductResponse;
import com.ecommerce.dto.Product.ProductUpdateRequest;
import com.ecommerce.entities.Product;
import com.ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public ProductResponse create(ProductCreateRequest req) {
        Product p = new Product();
        p.setMerchantId(req.getMerchantId());
        p.setName(req.getName());
        p.setPrice(req.getPrice());
        p.setStock(req.getStock());

        Product saved = productRepository.save(p);
        return toResponse(saved);
    }


    public ProductResponse get(Long id) {
        Product p = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found: " + id));
        return toResponse(p);
    }


    public Page<ProductResponse> list(Pageable pageable) {
        return productRepository.findAll(pageable).map(this::toResponse);
    }


    public ProductResponse update(Long id, ProductUpdateRequest req) {
        Product p = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found: " + id));

        if (req.getName() != null && !req.getName().isBlank()) {
            p.setName(req.getName());
        }
        if (req.getPrice() != null) {
            p.setPrice(req.getPrice());
        }
        if (req.getStock() != null) {
            p.setStock(req.getStock());
        }

        Product saved = productRepository.save(p);
        return toResponse(saved);
    }


    public void delete(Long id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product not found: " + id);
        }
        productRepository.deleteById(id);
    }

    private ProductResponse toResponse(Product p) {
        ProductResponse res = new ProductResponse();
        res.setId(p.getId());
        res.setMerchantId(p.getMerchantId());
        res.setName(p.getName());
        res.setPrice(p.getPrice());
        res.setStock(p.getStock());
        return res;
    }
}