package com.example.practices.services;

import com.example.practices.model.ProductEntity;
import com.example.practices.repo.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServices {

    @Autowired
    private ProductRepository pro;

    // Renamed to 'save' because this adds a product, doesn't get 'all'
    public ProductEntity save(ProductEntity prod){
        return pro.save(prod);
    }

    public List<ProductEntity> getAll(){
        return pro.findAll();
    }

    public ProductEntity getById(Long id){
        // Changed FindByID to findById (Standard JPA method)
        return this.pro.findById(id).orElse(null);
    }

    public ProductEntity update(Long id, ProductEntity prod) {

        prod.setId(id);
        return pro.save(prod);
    }

    public void deleteById(Long id){
        pro.deleteById(id);
    }
    public List<ProductEntity> getByName(String name) {
        return pro.findByName(name);
    }

    public List<ProductEntity>getPrice(double price){

        return pro.getPrice(price);
    }
}