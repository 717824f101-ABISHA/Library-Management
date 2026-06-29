package com.wipro.book.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.wipro.book.bean.AuthorBean;
import com.wipro.book.bean.BookBean;
import com.wipro.book.dao.AuthorDAO;
import com.wipro.book.service.Administrator;

/**
 * Servlet implementation class MainServlet
 */
@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Administrator admin=new Administrator();
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public MainServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String operation = request.getParameter("operation");

		if ("AddBooks".equals(operation)) {
			String result = addBook(request);

			if ("FAILURE".equals(result)) {
				response.sendRedirect("Failure.html");
			} else if("SUCCESS".equals(result)){
				response.sendRedirect("Menu.html");
			}
			else {
				response.sendRedirect("Invalid.html");
			}
		}

		else if ("Search".equals(operation)) {
			String isbn=request.getParameter("isbn");
			BookBean bookBean = viewBook(isbn);

			if (bookBean == null) {
				response.sendRedirect("Invalid.html");
			} else {
				request.setAttribute("bookBean", bookBean);
				RequestDispatcher rd = request.getRequestDispatcher("View.jsp");
				rd.forward(request, response);
			}
		}
	}
	public String addBook(HttpServletRequest request) {
		BookBean bookbean=new BookBean();
		AuthorDAO authorDAO = new AuthorDAO();
		bookbean.setIsbn(request.getParameter("isbn"));
		bookbean.setBooktitle(request.getParameter("booktitle"));
		bookbean.setBooktype(request.getParameter("booktype").charAt(0));
		AuthorBean author =authorDAO.getAuthor(request.getParameter("authorname"));
		bookbean.setAuthor(author);
		float cost = Float.parseFloat(request.getParameter("cost"));
		bookbean.setCost(cost);
		return admin.addBook(bookbean);
	}
	public BookBean viewBook(String isbn) {
		return admin.viewBook(isbn);
	}

}
