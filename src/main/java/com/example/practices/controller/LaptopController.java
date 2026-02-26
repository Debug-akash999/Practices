package com.example.practices.controller;

import com.example.practices.model.LaptopEntity;
import com.example.practices.services.LaptopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/laptop")
public class LaptopController {
    @Autowired
    private LaptopService ser;
    @PostMapping("/save")
    public ResponseEntity saveLaptop(@RequestBody LaptopEntity po){
        return ResponseEntity.ok(saveLaptop(po));
    }



}
