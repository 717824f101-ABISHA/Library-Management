package com.wipro.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.wipro.book.bean.AuthorBean;
import com.wipro.book.util.DBUtil;

public class AuthorDAO {
	Connection con= DBUtil.getDBConnection();
	PreparedStatement ps;
	ResultSet rs;
	
 public AuthorBean getAuthor(int AuthorCode) {
	 try {
		  AuthorBean author=new AuthorBean();
		 ps=con.prepareStatement("SELECT * FROM AUTHOR_TBL WHERE AUTHOR_CODE=?");
		 ps.setInt(1,AuthorCode);
		 rs=ps.executeQuery();
		 if(rs.next()) {
			 author.setAuthorCode(rs.getInt(1));
			 author.setAuthorName(rs.getString(2));
			 author.setContactNo(rs.getLong(3));
			 return author;
		 }
		 return null;
	 }catch(SQLException e) {
		 e.printStackTrace();
	 }
	return null;
 }
 public AuthorBean getAuthor(String AuthorName) {
	 try {
		  AuthorBean author=new AuthorBean();
		 ps=con.prepareStatement("SELECT * FROM AUTHOR_TBL WHERE AUTHOR_NAME=?");
		 ps.setString(1,AuthorName);
		 rs=ps.executeQuery();
		 if(rs.next()) {
			 author.setAuthorCode(rs.getInt(1));
			 author.setAuthorName(rs.getString(2));
			 author.setContactNo(rs.getLong(3));
			 return author;
		 }
		 return null;
	 }catch(SQLException e) {
		 e.printStackTrace();
	 }
	return null;
 }
}
