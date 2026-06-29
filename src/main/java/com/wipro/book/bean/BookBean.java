package com.wipro.book.bean;

public class BookBean {
  private String isbn;
  private String booktitle;
  private char booktype;
  private AuthorBean author;
  private float cost;
  
  public BookBean() {
	super();
}
  
  public BookBean(String isbn, String booktitle, char booktype, AuthorBean author, float cost) {
	super();
	this.isbn = isbn;
	this.booktitle = booktitle;
	this.booktype = booktype;
	this.author = author;
	this.cost = cost;
}

  public String getIsbn() {
	return isbn;
  }
  public void setIsbn(String isbn) {
	this.isbn = isbn;
  }
  public String getBooktitle() {
	return booktitle;
  }
  public void setBooktitle(String booktitle) {
	this.booktitle = booktitle;
  }
  public char getBooktype() {
	return booktype;
  }
  public void setBooktype(char booktype) {
	this.booktype = booktype;
  }
  public AuthorBean getAuthor() {
	return author;
  }
  public void setAuthor(AuthorBean author) {
	this.author = author;
  }
  public float getCost() {
	return cost;
  }
  public void setCost(float cost) {
	this.cost = cost;
  }
  
}
