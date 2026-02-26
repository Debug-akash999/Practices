package com.example.practices.services;

import com.example.practices.model.LaptopEntity;
import com.example.practices.repo.LaptopRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class LaptopService {

    @Autowired
    private LaptopRepo repo;

    public LaptopEntity saveLaptop(LaptopEntity po){
        return repo.save(po);
    }

    public List getAll(){
        return  repo.findAll();
    }
    public LaptopEntity updateById(LaptopEntity po, Long id){

         LaptopEntity m =repo.findById(id);
             m.setBrandName(po.getBrandName());
             m.setPrice(po.getPice());
             return repo.save(m);

    }
}
