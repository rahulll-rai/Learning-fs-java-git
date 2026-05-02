

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Connection con;
    public void init(ServletConfig config) {
    	try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rahul","root","110110");
			
		} catch (Exception e) {
			System.out.println(e);
		}
    	
    }
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		String username = request.getParameter("un");
		String password = request.getParameter("pass");
		try {
			response.setContentType("text/html");
			PreparedStatement st = con.prepareStatement("select *from user where username=? and password = ?");
			st.setString(1, username);
			st.setString(2, password);
			ResultSet rs = st.executeQuery();
			if(rs.next()) {
				String name = rs.getString("name");
				out.println("Welcome "+name);
				out.println("Click <a href=\"/LoginSystem/Login.jsp\">here</a>");
			}
			else {
				out.println("Login failure");
				out.println("Click <a href=\"/LoginSystem/Login.jsp\">here</a>");
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
