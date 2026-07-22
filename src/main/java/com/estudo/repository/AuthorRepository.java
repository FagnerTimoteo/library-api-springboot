package com.estudo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.estudo.entities.Author;

public interface AuthorRepository extends JpaRepository<Author, Long>{

}
