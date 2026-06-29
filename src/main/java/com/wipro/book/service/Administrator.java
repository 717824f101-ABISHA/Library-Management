package com.wipro.book.service;
import com.wipro.book.bean.BookBean;
import com.wipro.book.dao.BookDAO;

public class Administrator {
    BookDAO bookdao=new BookDAO();
    public String addBook(BookBean bookbean) {
    	if(bookbean!=null &&!bookbean.getBooktitle().trim().isEmpty()&&!bookbean.getIsbn().trim().isEmpty()&&bookbean.getBooktype() !=' ' &&(bookbean.getBooktype()=='G'||bookbean.getBooktype()=='T')&&bookbean.getCost()!=0&&!bookbean.getAuthor().getAuthorName().trim().isEmpty()) {
    		int result= bookdao.createBook(bookbean);
    		if(result==1) {		
    			return "SUCCESS";
    		}
    		else {
    			return "FAILURE";
    		}
    	}
    	return "INVALID";
    }
    public BookBean viewBook(String isbn) {
    	if(isbn==null|| isbn.trim().isEmpty()) {
    		return null;
    	}
    	return bookdao.fetchBook(isbn);
    }
}
