package com.example.springProject.repositories;

import com.example.springProject.entity.book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface bookRepository extends JpaRepository<book,Integer> {
}
