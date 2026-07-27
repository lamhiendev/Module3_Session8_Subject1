package com.github.hienlamdev.bookstore.Controller;

import com.github.hienlamdev.bookstore.Model.DTO.BookCreateDTO;
import com.github.hienlamdev.bookstore.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/Books")
public class BookController {
    @Autowired
    private BookService bookService;
    @PostMapping
    public ResponseEntity<String> createBook(@ModelAttribute  BookCreateDTO bookCreateDTO) {
        //logic xử lý
        bookService.CreateBook(bookCreateDTO);
        return new ResponseEntity<>("Book created", HttpStatus.CREATED);
    }
}
