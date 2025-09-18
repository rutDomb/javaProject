package com.example.springProject.services;

import com.example.springProject.entity.book;
import com.example.springProject.entity.client;
import com.example.springProject.repositories.bookRepository;
import com.example.springProject.repositories.clientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class bookService {
    private final bookRepository BookRepository ;


    public List<book> getAllBook(){
        return  BookRepository.findAll();
    }

    public book getByIdBook(int id){
        return  BookRepository.findById(id).get();
    }

    public void addBook(book b){
        BookRepository.save(b);
    }

    public String deleteBook(int id){
        if(BookRepository.existsById(id))
        {
            book b=BookRepository.findById(id).get();
            BookRepository.deleteById(id);
            return b.getName()+" deleted";
        }
        return  "the book dont exist";
    }
}
