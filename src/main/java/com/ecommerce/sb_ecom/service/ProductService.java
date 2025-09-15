package com.ecommerce.sb_ecom.service;


import com.ecommerce.sb_ecom.model.Product;
import com.ecommerce.sb_ecom.payload.ProductDTO;
import com.ecommerce.sb_ecom.payload.ProductResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface ProductService {
    ProductDTO addProduct(ProductDTO product, Long categoryId);
    ProductResponse getAllProductsForAdmin(Integer pageNumber,Integer pageSize,String sortByField,String sortOrder);
    ProductResponse getProductsByCategory(Long categoryId);
    ProductResponse getProductsByKeyword(String keyword);
    ProductDTO updateProduct(ProductDTO product,Long productId);
    ProductDTO deleteProduct(Long productId);
    ProductDTO updateImageOnProduct(Long productId, MultipartFile file) throws IOException;

    ProductResponse getAllProducts(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder, String keyword, String categoryName);
}
