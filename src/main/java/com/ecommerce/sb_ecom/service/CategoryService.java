package com.ecommerce.sb_ecom.service;
import java.util.*;
import com.ecommerce.sb_ecom.model.Category;
import com.ecommerce.sb_ecom.payload.CategoryDTO;
import com.ecommerce.sb_ecom.payload.CategoryResponse;

public interface CategoryService {
    CategoryResponse getAllCategories(Integer pageNumber,Integer pageSize,String sortByField,String sortOrder);
    CategoryDTO createCategory(CategoryDTO cg);
    CategoryDTO deleteCategory(Long cgId);
    CategoryDTO updateCategory(CategoryDTO category,Long categoryId);
}
