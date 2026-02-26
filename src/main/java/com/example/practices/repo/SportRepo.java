package com.example.practices.repo;

import com.example.practices.model.SportEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SportRepo extends JpaRepository<SportEntity, Long> {

}
