package com.example.practices.controller;

import com.example.practices.model.ProductEntity;
import com.example.practices.services.ProductServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {
    @Autowired
    private ProductServices ser;

    @PostMapping("/save")

    public ProductEntity sava(@RequestBody ProductEntity prod) {
        return ser.save(prod);
    }

    @GetMapping("/ak")
    public List<ProductEntity> getAll()
    {
        return ser.getAll()
;    }
@PutMapping("/{id}")

    public ProductEntity updateAll(@PathVariable Long  id, @RequestBody ProductEntity pro){
        return ser.update(id,pro);
}
@GetMapping("/{id}")
public ProductEntity getById(@PathVariable Long id){
        return ser.getById(id);
}
@DeleteMapping("/{id}")
     public String deleteById( @PathVariable Long id){
        ser.deleteById(id);
    return "delete the product";
    }
    @GetMapping("/tech/{name}")
    public List<ProductEntity> getByTechnology(@PathVariable("name") String name) {
        return ser.getByName(name);
    }
    @GetMapping("/price/{price}")

    public List<ProductEntity> getPrices(@PathVariable double prices){
        return ser.getPrice(prices)
;    }

}
