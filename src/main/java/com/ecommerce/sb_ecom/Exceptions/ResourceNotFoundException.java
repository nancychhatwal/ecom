package com.ecommerce.sb_ecom.Exceptions;

public class ResourceNotFoundException extends RuntimeException {
    private String resourceName;
    private String field;
    private String fieldName;
    private Long fieldId;
    public ResourceNotFoundException(String resource,String field,String fieldName,Long fieldId){
        this.resourceName=resource;
        this.field=field;
        this.fieldName=fieldName;
        this.fieldId=fieldId;
    }

    public ResourceNotFoundException(String message) {
       super(message);
    }

    public ResourceNotFoundException(String resourceName, String field, String fieldName) {
        this.resourceName = resourceName;
        this.field = field;
        this.fieldName = fieldName;
    }

    public ResourceNotFoundException(String resourceName, String field, Long fieldId) {
        /***String formattedString = String.format(formatString, arguments...);***/
        super(String.format("%s not found with %s:%d",resourceName,field,fieldId));/*Constructs a new runtime exception
                                                                                    with the specified detail message.*/
        this.resourceName = resourceName;
        this.field = field;
        this.fieldId = fieldId;
    }
}
