package com.ecommerce.sb_ecom.service;

import com.ecommerce.sb_ecom.Exceptions.APIException;
import com.ecommerce.sb_ecom.Exceptions.ResourceNotFoundException;
import com.ecommerce.sb_ecom.model.Category;
import com.ecommerce.sb_ecom.payload.CategoryDTO;
import com.ecommerce.sb_ecom.payload.CategoryResponse;
import com.ecommerce.sb_ecom.repositories.CategoryRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CategoryServiceImpl implements CategoryService {
    //List<Category> categories = new ArrayList<>();
    @Autowired
    private CategoryRepository categoryRepo;
    @Autowired
    private ModelMapper modelMapper;
    //private Long nextId=1L;
    @Override
    public CategoryResponse getAllCategories(Integer pageNumber,Integer pageSize,String sortByField,String sortOrder) {
        Sort sortData = sortOrder.equalsIgnoreCase("asc") ? Sort.by(sortByField).ascending()
                                                                      : Sort.by(sortByField).descending();
        Pageable pageable = PageRequest.of(pageNumber,pageSize,sortData);
        Page<Category> page = categoryRepo.findAll(pageable);
        List<Category> categoryList = page.getContent();
       // List<Category> categoryList = categoryRepo.findAll();
        if(categoryList.isEmpty()){
            throw new ResourceNotFoundException("There are no categories present.");
        }
        List<CategoryDTO> categoryDto = categoryList.stream().map(category->modelMapper.map(category,CategoryDTO.class)).toList();
        CategoryResponse categoryResponse = new CategoryResponse();
        categoryResponse.setContent(categoryDto);
        categoryResponse.setPageNumber(page.getNumber());
        categoryResponse.setPageSize(page.getSize());
        categoryResponse.setTotalElements(page.getTotalElements());
        categoryResponse.setTotalPages(page.getTotalPages());
        categoryResponse.setLastPage(page.isLast());
        return categoryResponse;
    }
    @Override
    public CategoryDTO createCategory(CategoryDTO cg) {
        Category category = modelMapper.map(cg,Category.class);
        Category categoryRec = categoryRepo.findByCategoryName(cg.getCategoryName());
        if(categoryRec != null){
            throw new APIException("A category already exists with this name!!");
        }
        //cg.setCategoryId(nextId++);
        Category saved = categoryRepo.save(category);
        CategoryDTO cgDto = modelMapper.map(saved,CategoryDTO.class);
        return cgDto;
    }
    @Override
    public CategoryDTO deleteCategory(Long cgId){
        Category cgRec = categoryRepo.findById(cgId).orElseThrow(()->new ResourceNotFoundException("Category","categoryId",cgId));
        categoryRepo.delete(cgRec);
        return modelMapper.map(cgRec,CategoryDTO.class);
    }
    @Override
    public CategoryDTO updateCategory(CategoryDTO cgDto,Long cgId){
        Category cgRec = categoryRepo.findById(cgId).orElseThrow(()->new ResourceNotFoundException("Category","categoryId",cgId));
        Category cg = modelMapper.map(cgDto,Category.class);
        cgRec.setCategoryName(cg.getCategoryName());
        return modelMapper.map(categoryRepo.save(cgRec),CategoryDTO.class);

    }
}
