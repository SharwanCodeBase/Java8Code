package com.happy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.happy.entity.Book;

public interface BookRepository extends JpaRepository<Book, Integer> {
}
