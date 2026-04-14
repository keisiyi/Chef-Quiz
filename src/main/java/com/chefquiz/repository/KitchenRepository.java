package com.chefquiz.repository;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.chefquiz.model.Kitchen;

public interface KitchenRepository extends JpaRepository<Kitchen, Long> {

    @Override
    @EntityGraph(attributePaths = {"chef", "chef.user"})
    List<Kitchen> findAll();

    @EntityGraph(attributePaths = {"chef", "chef.user"})
    List<Kitchen> findByChefUserUsername(String username);
}
