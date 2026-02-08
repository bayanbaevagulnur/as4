package com.example.as4.repository;


import com.example.as4.model.entity.KarateGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KarateGroupRepository extends JpaRepository<KarateGroup, Long> {
}
