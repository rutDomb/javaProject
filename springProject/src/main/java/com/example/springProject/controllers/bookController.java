package com.example.springProject.controllers;

import com.example.springProject.entity.book;
import com.example.springProject.entity.client;
import com.example.springProject.services.bookService;
import com.example.springProject.services.clientService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/bookController")
public class bookController {
    private final bookService BookService;

    @GetMapping("/getAll")
    public List<book> getAll(){
        return BookService.getAllBook();
    }


    @GetMapping("/get/{id}")
    public book getByIdBook(@PathVariable int id){
        return BookService.getByIdBook(id);
    }

    @PostMapping("/addBook")
    public void addBook(@RequestBody book c){
        BookService.addBook(c);
    }

    @DeleteMapping("/deleteBook/{id}")
    public void deleteBook(@PathVariable int id){
        BookService.deleteBook(id);
    }
}
