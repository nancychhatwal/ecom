package com.ecommerce.sb_ecom.service;

import com.ecommerce.sb_ecom.Exceptions.APIException;
import com.ecommerce.sb_ecom.Exceptions.ResourceNotFoundException;
import com.ecommerce.sb_ecom.config.AppConstants;
import com.ecommerce.sb_ecom.model.Cart;
import com.ecommerce.sb_ecom.model.CartItem;
import com.ecommerce.sb_ecom.model.Category;
import com.ecommerce.sb_ecom.model.Product;
import com.ecommerce.sb_ecom.payload.ProductDTO;
import com.ecommerce.sb_ecom.payload.ProductResponse;
import com.ecommerce.sb_ecom.repositories.CartItemRepository;
import com.ecommerce.sb_ecom.repositories.CartRepository;
import com.ecommerce.sb_ecom.repositories.CategoryRepository;
import com.ecommerce.sb_ecom.repositories.ProductRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

import static org.hibernate.internal.util.collections.ArrayHelper.forEach;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepository prodRepo;
    @Autowired
    private CategoryRepository cgRepo;
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private FileService fileService;
    @Autowired
    private CartRepository cartRepo;
    @Autowired
    private CartItemRepository cartItemRepo;
    @Value("${image.base.url}")
    private String imageBaseUrl;
    @Override
    public ProductDTO addProduct(ProductDTO pdto, Long categoryId){
        Product product = modelMapper.map(pdto,Product.class);
        Product prod = prodRepo.findByProductName(pdto.getProductName());
        if(prod != null){
            throw new APIException("This product already exists");
        }
        Category cg = cgRepo.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category","categoryId",categoryId));
        product.setCategory(cg);
        double splPrice = calculateSpecialPrice(product.getPrice(),product.getDiscount());
        product.setSpecialPrice(splPrice);
        product.setImage("default.png");
        Product savedProduct = prodRepo.save(product);
       // System.out.println("SAVED PRODUCT->"+savedProduct.toString());
        ProductDTO prodDTO = modelMapper.map(savedProduct,ProductDTO.class);
        return prodDTO;
    }

    @Override
    public ProductResponse getAllProducts(Integer pageNumber,Integer pageSize,String sortByField,String sortOrder,String keyword,String categoryName){

        Sort sortByAndOrder = sortOrder.equalsIgnoreCase("asc")
                ? Sort.by(sortByField).ascending()
                : Sort.by(sortByField).descending();

        Pageable pageDetails = PageRequest.of(pageNumber, pageSize, sortByAndOrder);
        Specification<Product> spec = (root, query, cb) -> null;;
        if (keyword != null && !keyword.isEmpty()) {
            spec = spec.and((root, query, criteriaBuilder) ->
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("productName")), "%" + keyword.toLowerCase() + "%"));
        }

        if (categoryName != null && !categoryName.isEmpty()) {
            spec = spec.and((root, query, criteriaBuilder) ->
                    criteriaBuilder.like(root.get("category").get("categoryName"), categoryName));
        }

        Page<Product> pageProducts = prodRepo.findAll(spec,pageDetails);

        List<Product> products = pageProducts.getContent();
        List<ProductDTO> productDTOS = products.stream()
                .map(product -> {
                    ProductDTO productDTO = modelMapper.map(product, ProductDTO.class);
                    productDTO.setImage(constructImageUrl(product.getImage()));
                    return productDTO;
                })
                .toList();

        ProductResponse productResponse = new ProductResponse();
        productResponse.setContent(productDTOS);
        productResponse.setPageNumber(pageProducts.getNumber());
        productResponse.setPageSize(pageProducts.getSize());
        productResponse.setTotalElements(pageProducts.getTotalElements());
        productResponse.setTotalPages(pageProducts.getTotalPages());
        productResponse.setLastPage(pageProducts.isLast());
        return productResponse;
    }

    @Override
    public ProductResponse getAllProductsForAdmin(Integer pageNumber,Integer pageSize,String sortByField,String sortOrder){
        List<Product> productList;
        Page<Product> productPage=null;
        //if pagination info is provided
        if(pageNumber != null && pageSize != null && sortOrder !=null && sortByField != null) {
            Sort sortObj = sortOrder.equalsIgnoreCase("asc") ? Sort.by(sortByField).ascending()
                    : Sort.by(sortByField).descending();
            Pageable pageable = PageRequest.of(pageNumber, pageSize, sortObj);
            System.out.println("pageable=>" + pageable.toString());
            //Page<Product> productPage = prodRepo.findAll(pageable);
            //List<Product> productList = productPage.getContent();
            productPage = prodRepo.findAll(pageable);
            productList = productPage.getContent();
        }
        else{
            productList = prodRepo.findAll();
        }
        System.out.println("productList=>"+productList.toString());
        List<ProductDTO> prodDTOList = productList.stream()
                                       .map(prod->{
                                           prod.setImage(constructImageUrl(prod.getImage()));
                                           ProductDTO pdto=modelMapper.map(prod,ProductDTO.class);
                                           return pdto;
                                       })
                                       .toList();
        ProductResponse res = new ProductResponse();
        res.setContent(prodDTOList);
        if(productPage != null) {
            res.setPageNumber(productPage.getNumber());
            res.setPageSize(productPage.getSize());
            res.setTotalElements(productPage.getTotalElements());
            res.setTotalPages(productPage.getTotalPages());
            res.setLastPage(productPage.isLast());
        }
        return res;
    }
    @Override
    public ProductResponse getProductsByCategory(Long categoryId){
     Category category = cgRepo.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category","categoryId",categoryId));
     List<Product> products = prodRepo.findByCategory(category);
     System.out.println("Products by Category->"+products.toString());
     List<ProductDTO> prodDTO = products.stream().map(prod->{
            prod.setImage(constructImageUrl(prod.getImage()));
            ProductDTO pdto=modelMapper.map(prod,ProductDTO.class);
            return pdto;
        }).toList();
     ProductResponse res = new ProductResponse();
     res.setContent(prodDTO);
     return res;
    }
    @Override
    public ProductResponse getProductsByKeyword(String keyword){
        List<Product> products = prodRepo.findByProductNameLikeIgnoreCase("%"+keyword+"%");
        if(products.isEmpty()){
            throw new APIException("There are no products containing this keyword.");
        }
        List<ProductDTO> prodDTO = products.stream().map(prod->{
            prod.setImage(constructImageUrl(prod.getImage()));
            ProductDTO pdto=modelMapper.map(prod,ProductDTO.class);
            return pdto;
        }).toList();
        ProductResponse res = new ProductResponse();
        res.setContent(prodDTO);
        return res;
    }
    @Override
    public ProductDTO updateProduct(ProductDTO pdto,Long productId){
        Product product = modelMapper.map(pdto,Product.class);
        Product prod = prodRepo.findById(productId).orElseThrow(()->new ResourceNotFoundException("Product","productId",productId));
        double splPrice = prod.getSpecialPrice();
        if((product.getPrice() != prod.getPrice()) || (product.getDiscount() != prod.getDiscount())){
            splPrice = calculateSpecialPrice(product.getPrice(),product.getDiscount());
            updateCartItems(productId,splPrice);
        }
        prod.setCategory(product.getCategory());
        prod.setSpecialPrice(splPrice);
        prod.setProductName(product.getProductName());
        prod.setDiscount(product.getDiscount());
        prod.setDescription(product.getDescription());
        prod.setPrice(product.getPrice());
        prod.setQuantity(product.getQuantity());
        Product updatedProd = prodRepo.save(prod);
        ProductDTO prodDto = modelMapper.map(updatedProd,ProductDTO.class);
        return prodDto;

    }
    @Override
    public ProductDTO deleteProduct(Long productId){
        Product product = prodRepo.findById(productId).orElseThrow(()->new ResourceNotFoundException("Product","productId",productId));
        prodRepo.delete(product);
        ProductDTO pdto = modelMapper.map(product,ProductDTO.class);
        return pdto;
    }
    @Override
    public ProductDTO updateImageOnProduct(Long productId, MultipartFile file) throws IOException {
        //Fetching the product from the database.
        Product product = prodRepo.findById(productId).orElseThrow(()->new ResourceNotFoundException("Product","productId",productId));
        //Uploading the image to the server.
        String dir= AppConstants.IMAGES_PATH;
        String fileName = fileService.uploadFile(dir,file);
        //Updating the product with the new filename.
        product.setImage(fileName);
        Product updatedProduct = prodRepo.save(product);
        ProductDTO pdto = modelMapper.map(updatedProduct,ProductDTO.class);
        return pdto;
    }

    public double calculateSpecialPrice(double price,double discount){
        return price-(price*discount/100);
    }
    public void updateCartItems(Long productId,Double splPrice){
        List<Cart> carts = cartRepo.findCartsByProductId(productId);
        List<CartItem> cartItems = new ArrayList<>();
        carts.forEach(cart -> {
            CartItem ci = cartItemRepo.findByCartIdAndProductId(cart.getCartId(),productId);
            double oldPrice=ci.getProductPrice();
            ci.setProductPrice(splPrice);
            cartItems.add(ci);
            cart.setTotalPrice(cart.getTotalPrice()-(ci.getQuantity()*oldPrice)+(ci.getQuantity()*splPrice));
        });
        cartItemRepo.saveAll(cartItems);
        cartRepo.saveAll(carts);
    }

    private String constructImageUrl(String imageName){
        return imageBaseUrl.endsWith("/") ? imageBaseUrl+imageName : imageBaseUrl+"/"+imageName;
    }

}
