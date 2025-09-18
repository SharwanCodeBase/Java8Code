package com.happy.entity;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "books")
public class Book {
	@Id
	private int id;
	private String bookName;
	private String autherName;
	private String publication;

	public Book(int id, String bookName, String autherName, String publication) {
		this.id = id;
		this.bookName = bookName;
		this.autherName = autherName;
		this.publication = publication;
	}

	public Book() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getBookName() {
		return bookName;
	}

	public void setBookName(String bookName) {
		this.bookName = bookName;
	}

	public String getAutherName() {
		return autherName;
	}

	public void setAutherName(String autherName) {
		this.autherName = autherName;
	}

	public String getPublication() {
		return publication;
	}

	public void setPublication(String publication) {
		this.publication = publication;
	}

	@Override
	public int hashCode() {
		return Objects.hash(autherName, bookName, id, publication);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Book other = (Book) obj;
		return Objects.equals(autherName, other.autherName) && Objects.equals(bookName, other.bookName)
				&& id == other.id && Objects.equals(publication, other.publication);
	}

	@Override
	public String toString() {
		return "Book [id=" + id + ", bookName=" + bookName + ", autherName=" + autherName + ", publication="
				+ publication + "]";
	}

}
