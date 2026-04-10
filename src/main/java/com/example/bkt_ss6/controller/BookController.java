package com.example.bkt_ss6.controller;

import com.example.bkt_ss6.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class BookController {
    @GetMapping("/books")
    public String akiwebfil(){
        List<Book> bookList=new ArrayList<>();
        bookList.add(new Book(1,"canon","a",20000));
        bookList.add(new Book(2,"nar","b",30000));
        bookList.add(new Book(3,"7 viên","c",25000));

        return "books";
    }

}
