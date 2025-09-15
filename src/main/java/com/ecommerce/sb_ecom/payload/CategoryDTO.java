package com.ecommerce.sb_ecom.payload;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;

public class CategoryDTO {
    private Long categoryId;
    @NotBlank(message="Category Name cannot be blank!!")
    private String categoryName;

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }
}
