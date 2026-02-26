package com.example.practices.services;

import com.example.practices.model.SportEntity;
import com.example.practices.repo.SportRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

import static java.lang.reflect.Array.get;

@Service
public class SportService {

    @Autowired
    private SportRepo repo;

    public SportEntity saveSport( SportEntity spo){

        return repo.save(spo);
    }
    public List<SportEntity>getAll(){
        return repo.findAll();
    }

    public SportEntity updateById(Long id, SportEntity spo){

        SportEntity existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Sport not found with id: " + id));

        existing.setPlayerName(spo.getPlayerName());
        existing.setPlayerCount(spo.getPlayerCount());
        existing.setPlayerRole(spo.getPlayerRole());

        return repo.save(existing);
    }

}
