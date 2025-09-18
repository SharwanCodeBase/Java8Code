package com.happy.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.happy.entity.Book;
import com.happy.service.BookService;

@RestController
@RequestMapping("/api")
public class BookController {
	@Autowired
	private BookService bookService;

	@GetMapping("/Books")
	public List<Book> getAllBooks() {
		return bookService.getAllBooks();
	}

	@GetMapping("/Books/{id}")
	public Book getBookById(@PathVariable int id) {
		return bookService.getBookById(id);
	}

	@PutMapping("/Books/{id}")
	public ResponseEntity<Book> updateBookById(@PathVariable int id, @RequestBody Book updatedBook) {
		Book updated = bookService.updateBookById(id, updatedBook);
		return new ResponseEntity<>(updated, HttpStatus.OK);
	}

	  @PostMapping("/Books")
	public ResponseEntity<Book> addBook(@RequestBody Book book) {
		Book savedBook = bookService.addBook(book);
		return new ResponseEntity<>(savedBook,HttpStatus.CREATED);

	}
	  @DeleteMapping("/Books/{id}")
	  public ResponseEntity<String> deleteBookById(@PathVariable int id){
		  bookService.deleteBookById(id);
		return new ResponseEntity<>("Book deleted succsfully",HttpStatus.OK);
		  
	  }
}
