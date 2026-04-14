package com.chefquiz.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.chefquiz.model.Chef;

public interface ChefRepository extends JpaRepository<Chef, Long> {

    @EntityGraph(attributePaths = {"user", "kitchens"})
    Optional<Chef> findByUserUsername(String username);

    @Override
    @EntityGraph(attributePaths = {"user", "kitchens"})
    List<Chef> findAll();
}
