package com.ecommerce.sb_ecom.Controller;

import com.ecommerce.sb_ecom.config.AppConstants;
import com.ecommerce.sb_ecom.model.Category;
import com.ecommerce.sb_ecom.payload.CategoryDTO;
import com.ecommerce.sb_ecom.payload.CategoryResponse;
import com.ecommerce.sb_ecom.service.CategoryService;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class Categories {
    @Autowired
    private CategoryService cgService;
    @GetMapping("/public/categories")
    public ResponseEntity<CategoryResponse> getCategories(
            @RequestParam(name="pageNumber" , defaultValue=AppConstants.PAGE_NUMBER , required = false) Integer pageNumber,
            @RequestParam(name="pageSize" ,defaultValue = AppConstants.PAGE_SIZE , required = false) Integer pageSize,
            @RequestParam(name="sortByField" , defaultValue = AppConstants.SORT_BY_FIELD_CATEGORY) String sortByField,
            @RequestParam(name="sortOrder" , defaultValue = AppConstants.SORT_ORDER_ASC) String sortOrder
    ){
        return new ResponseEntity<>(cgService.getAllCategories(pageNumber,pageSize,sortByField,sortOrder),HttpStatus.OK);
    }
    @PostMapping("/public/categories")
    public ResponseEntity<CategoryDTO> addCategories(@Valid @RequestBody CategoryDTO cgDto){
        CategoryDTO res= cgService.createCategory(cgDto);
        return new ResponseEntity<>(res,HttpStatus.CREATED);
    }
    @DeleteMapping("/public/categories/{categoryId}")
    public ResponseEntity<CategoryDTO> deleteCategory(@PathVariable Long categoryId){

        return new ResponseEntity(cgService.deleteCategory(categoryId), HttpStatus.OK);/*HttpStatus is an enum or a constants class where all the
                                                                                             statuses and other response related values are defined,
                                                                                             so we can directly use them*/
    }
//    public ResponseEntity deleteCategory(@PathVariable Long categoryId){
//            return new ResponseEntity(cgService.deleteCategory(categoryId), HttpStatus.OK);/*HttpStatus is an enum or a constants class where all the
//                                                                                             statuses and other response related values are defined,
//                                                                                             so we can directly use them*/
//    }
    @PutMapping("/public/categories/{categoryId}")
    public ResponseEntity<String> updateCategory(@Valid @RequestBody CategoryDTO cgDto,@PathVariable Long categoryId){
            CategoryDTO categoryDTO=cgService.updateCategory(cgDto,categoryId);
            return new ResponseEntity(categoryDTO,HttpStatus.OK);
    }
}
