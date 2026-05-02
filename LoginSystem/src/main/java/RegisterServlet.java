

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.*;



public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Connection con;
	public void init(ServletConfig config) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rahul","root","110110");
			
			
		}catch (Exception e) {
			System.out.println(e);
		}
	}
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		String name = request.getParameter("n");
		String username = request.getParameter("un");
		String Password = request.getParameter("pass");
		try {
			response.setContentType("text/html");
			PreparedStatement st = con.prepareStatement("insert into user values(?, ?, ?)");
			st.setString(1, name);
			st.setString(2, username);
			st.setString(3, Password);
			st.executeUpdate();
			out.println("Register Successfully<br>");
			out.println("Click <a href=\"/LoginSystem/Login.jsp\">here</a>");
		}catch (Exception e) {
			System.out.println(e);
		}
		out.close();
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
