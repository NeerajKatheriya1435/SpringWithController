package com.crud.newapp.mapper;

import com.crud.newapp.dto.ProductDTO;
import com.crud.newapp.entity.Category;
import com.crud.newapp.entity.Product;

public class ProductMapper {

    //entity to dto
    public static ProductDTO toProductDTO(Product product){

        return new ProductDTO(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getCategory().getId()
        );
    }


    // dto to entity
    public static Product toProductEntity(ProductDTO productDTO, Category category){
        Product product=new Product();
        product.setName(productDTO.getName());
        product.setPrice(productDTO.getPrice());
        product.setCategory(category);

        return product;
    }
}
