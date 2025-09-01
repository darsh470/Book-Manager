package com.model;

public class Book {
	private int id;
	private String tittle;
	private String author;
	private String username;

	public Book() {}
	
	public Book(int id, String tittle, String author, String username) {
		super();
		this.id = id;
		this.tittle = tittle;
		this.author = author;
		this.username = username;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTittle() {
		return tittle;
	}

	public void setTittle(String tittle) {
		this.tittle = tittle;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}
	
	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}
}
