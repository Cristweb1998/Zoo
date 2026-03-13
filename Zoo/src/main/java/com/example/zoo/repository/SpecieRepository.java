package com.example.zoo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.zoo.entity.Specie;

public interface SpecieRepository extends JpaRepository<Specie, Integer> {

	
}