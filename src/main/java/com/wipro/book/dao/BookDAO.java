package com.wipro.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.wipro.book.bean.AuthorBean;
import com.wipro.book.bean.BookBean;
import com.wipro.book.util.DBUtil;

public class BookDAO {
 Connection con=DBUtil.getDBConnection();
 PreparedStatement ps;
 ResultSet rs;
 public BookBean fetchBook(String isbn) {
	 try {
		 BookBean bookbean=new BookBean();
		 ps=con.prepareStatement("SELECT * FROM BOOK_TBL1 WHERE ISBN=?");
		 ps.setString(1,isbn);
		 rs=ps.executeQuery();
		 if(rs.next()) {
			 bookbean.setIsbn(rs.getString(1));
			 bookbean.setBooktitle(rs.getString(2));
			 bookbean.setBooktype(rs.getString(3).charAt(0));
			 AuthorDAO authordao= new AuthorDAO();
			 AuthorBean authorBean=authordao.getAuthor(rs.getInt("AUTHOR_CODE"));
			 bookbean.setAuthor(authorBean);
			 bookbean.setCost(rs.getFloat(5));
		 }
		 return bookbean;
	 }catch(SQLException e) {
		 e.printStackTrace();
	 }
	 return null;
 }
 public int createBook(BookBean bookBean) {
	 try {
	 ps= con.prepareStatement("INSERT INTO BOOK_TBL1 VALUES(?,?,?,?,?)");
	 ps.setString(1,bookBean.getIsbn());
	 ps.setString(2,bookBean.getBooktitle());
	 ps.setString(3,String.valueOf(bookBean.getBooktype()));
	 ps.setInt(4,bookBean.getAuthor().getAuthorCode() );
	 ps.setFloat(5,bookBean.getCost());
	 int records=ps.executeUpdate();
	 if(records>0) {
		 return 1;
	 }
	 } catch(SQLException e) {
		 e.printStackTrace();
	 }
	 return 0;
 }
 
}
