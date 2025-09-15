package com.ecommerce.sb_ecom.Controller;
import com.ecommerce.sb_ecom.config.AppConstants;
import com.ecommerce.sb_ecom.payload.ProductDTO;
import com.ecommerce.sb_ecom.payload.ProductResponse;
import com.ecommerce.sb_ecom.service.ProductService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api")
public class ProductController  {
    @Autowired
    private ProductService productService;
    @PostMapping("/admin/categories/{categoryId}/product")
    public ResponseEntity<ProductDTO> addProducts(@Valid @RequestBody ProductDTO product,
                                                  @PathVariable Long categoryId){
        return new ResponseEntity<>(productService.addProduct(product,categoryId), HttpStatus.CREATED);

    }
    @GetMapping("/admin/products")
    public ResponseEntity<ProductResponse> getAllProductsForAdmin(
            @RequestParam(name="pageNumber", required=false) Integer pageNumber,
            @RequestParam(name="pageSize", required=false) Integer pageSize,
            @RequestParam(name="sortByField",required=false) String sortByField,
            @RequestParam(name="sortOrder", required=false) String sortOrder
            ){
        return new ResponseEntity<>(productService.getAllProductsForAdmin(pageNumber,pageSize,sortByField,sortOrder),HttpStatus.OK);
    }
    @GetMapping("/public/products")
    public ResponseEntity<ProductResponse> getAllProducts(
            @RequestParam(name = "keyword", required = false) String keyword,
            @RequestParam(name = "categoryName", required = false) String categoryName,
            @RequestParam(name = "pageNumber", defaultValue = AppConstants.PAGE_NUMBER, required = false) Integer pageNumber,
            @RequestParam(name = "pageSize", defaultValue = AppConstants.PAGE_SIZE, required = false) Integer pageSize,
            @RequestParam(name = "sortBy", defaultValue = AppConstants.SORT_BY_FIELD_PRODUCT, required = false) String sortBy,
            @RequestParam(name = "sortOrder", defaultValue = AppConstants.SORT_ORDER_ASC, required = false) String sortOrder
    ){

        ProductResponse productResponse = productService.getAllProducts(pageNumber, pageSize, sortBy, sortOrder, keyword, categoryName);
        return new ResponseEntity<>(productResponse,HttpStatus.OK);
    }
    @GetMapping("/public/categories/{categoryId}/products")
    public ResponseEntity<ProductResponse> getProductsByCategory(@PathVariable Long categoryId){
        return new ResponseEntity(productService.getProductsByCategory(categoryId),HttpStatus.OK);
    }
    @GetMapping("/public/products/{keyword}")
    public ResponseEntity<ProductResponse> getProductsByKeyword(@PathVariable String keyword){
        return new ResponseEntity(productService.getProductsByKeyword(keyword),HttpStatus.FOUND);
    }
    @PutMapping("/admin/products/{productId}")
    public ResponseEntity<ProductDTO> updateProduct(@Valid @RequestBody ProductDTO product,@PathVariable Long productId){
        return new ResponseEntity<>(productService.updateProduct(product,productId),HttpStatus.OK);
    }
    @DeleteMapping("/admin/products/{productId}")
    public ResponseEntity<ProductDTO> deleteProduct(@PathVariable Long productId){
        return new ResponseEntity<>(productService.deleteProduct(productId),HttpStatus.OK);
    }
    @PutMapping("/admin/products/{productId}/image")
    public ResponseEntity<ProductDTO> uploadImage(@PathVariable Long productId,
                                                  @RequestParam(name="image") MultipartFile file) throws IOException {
        return new ResponseEntity<>(productService.updateImageOnProduct(productId,file),HttpStatus.OK);
    }
}
