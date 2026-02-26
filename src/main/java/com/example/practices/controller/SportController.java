package com.example.practices.controller;

import com.example.practices.model.SportEntity;
import com.example.practices.services.SportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sport")
public class SportController {

    @Autowired
    private SportService ser;
    @PostMapping("/save")
    public ResponseEntity<SportEntity> save(@RequestBody SportEntity spo){
 return ResponseEntity.ok(ser.saveSport(spo));
    }
    @GetMapping("/mk")
    public ResponseEntity<List<SportEntity>>getAll(){
        return ResponseEntity.ok(ser.getAll());
    }
    @PutMapping("/{id}")
    public ResponseEntity<SportEntity> updateById(
            @PathVariable Long id,
            @RequestBody SportEntity spo) {

        SportEntity updated = ser.updateById(id, spo);

        return ResponseEntity.ok(updated);
    }

    }



