package com.estudo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.estudo.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long> {}