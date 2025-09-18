package com.happy.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.happy.entity.Book;
import com.happy.repository.BookRepository;

@Service
public class BookService {
	@Autowired
	private BookRepository bookRepository;

	public List<Book> getAllBooks() {
		return bookRepository.findAll();
	}

	public Book getBookById(int id) {
		return bookRepository.findById(id).get();
	}

	public Book updateBookById(int id, Book updatedBook) {
		Book existingBook = bookRepository.findById(id).get();
		existingBook.setBookName(updatedBook.getBookName());
		existingBook.setAutherName(updatedBook.getAutherName());
		existingBook.setPublication(updatedBook.getPublication());
		return bookRepository.save(existingBook);

	}
	public Book addBook(Book book) {
		return bookRepository.save(book);
	}
	public void deleteBookById(int id) {
		bookRepository.deleteById(id);
	}
}