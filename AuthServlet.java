package in.skillmatrix;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;
import java.io.IOException;
import java.sql.*;

@WebServlet({"/login","/logout"})
public class AuthServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        String path=req.getServletPath();
        if ("/logout".equals(path)) { req.getSession().invalidate(); res.sendRedirect("login.jsp"); return; }
        String u=req.getParameter("username"), p=req.getParameter("password");
        try(Connection c=DB.getConnection(); PreparedStatement ps=c.prepareStatement("SELECT id FROM admins WHERE username=? AND password=?")) {
            ps.setString(1,u); ps.setString(2,p);
            try(ResultSet rs=ps.executeQuery()) {
                if(rs.next()){ req.getSession(true).setAttribute("admin",u); res.sendRedirect("dashboard"); }
                else { req.setAttribute("error","Invalid username or password"); req.getRequestDispatcher("login.jsp").forward(req,res); }
            }
        } catch(SQLException e){ throw new ServletException("Database connection failed. Check DB_URL, DB_USER, DB_PASSWORD and import database/skill_matrix.sql.",e); }
    }
}
