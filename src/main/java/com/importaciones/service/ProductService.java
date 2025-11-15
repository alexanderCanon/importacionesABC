package com.importaciones.service;

import com.importaciones.dto.ProductDTO;
import java.util.List;

public interface ProductService {
    List<ProductDTO> getAllProducts();
    ProductDTO getProductBySku(String sku);
    ProductDTO createProduct(ProductDTO productDTO);
}
