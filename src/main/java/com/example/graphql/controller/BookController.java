package com.example.graphql.controller;

import com.example.graphql.model.Book;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class BookController {
    private final List<Book> books = List.of(
            new Book("1", "Clean Code", "Robert C. Martin"),
            new Book("2", "Effective Java", "Joshua Bloch")
    );
    @QueryMapping
    public Book bookById(@Argument String id){
        return books.stream()
                .filter(b->b.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
    @QueryMapping
    public List<Book> allBooks(){
        return books;
    }
}
