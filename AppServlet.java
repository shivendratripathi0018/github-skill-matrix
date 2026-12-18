package in.skillmatrix;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;
import java.io.IOException;
import java.sql.*;

@WebServlet(urlPatterns={"/dashboard","/employees","/skills","/assessments","/reports"})
public class AppServlet extends HttpServlet {
    private boolean auth(HttpServletRequest req,HttpServletResponse res)throws IOException {
        if(req.getSession().getAttribute("admin")==null){res.sendRedirect("login.jsp");return false;} return true;
    }
    protected void doGet(HttpServletRequest req,HttpServletResponse res)throws IOException,ServletException{
        if(!auth(req,res))return;
        String path=req.getServletPath();
        try(Connection c=DB.getConnection()){
            if(path.equals("/employees")){ try(Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT * FROM employees ORDER BY id DESC")){req.setAttribute("rows",r); req.getRequestDispatcher("employees.jsp").forward(req,res);} }
            else if(path.equals("/skills")){try(Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT * FROM skills ORDER BY name")){req.setAttribute("rows",r);req.getRequestDispatcher("skills.jsp").forward(req,res);}}
            else if(path.equals("/assessments")){req.setAttribute("employees",c.createStatement().executeQuery("SELECT id,name FROM employees ORDER BY name"));req.setAttribute("skills",c.createStatement().executeQuery("SELECT id,name FROM skills ORDER BY name"));req.getRequestDispatcher("assessments.jsp").forward(req,res);}
            else if(path.equals("/reports")){try(Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT e.name employee,s.name skill,a.proficiency FROM assessments a JOIN employees e ON e.id=a.employee_id JOIN skills s ON s.id=a.skill_id ORDER BY e.name,s.name")){req.setAttribute("rows",r);req.getRequestDispatcher("reports.jsp").forward(req,res);}}
            else {req.setAttribute("employeeCount",scalar(c,"SELECT COUNT(*) FROM employees"));req.setAttribute("skillCount",scalar(c,"SELECT COUNT(*) FROM skills"));req.setAttribute("assessmentCount",scalar(c,"SELECT COUNT(*) FROM assessments"));req.getRequestDispatcher("dashboard.jsp").forward(req,res);}
        }catch(SQLException e){throw new ServletException(e);}
    }
    private int scalar(Connection c,String q)throws SQLException{try(Statement s=c.createStatement();ResultSet r=s.executeQuery(q)){r.next();return r.getInt(1);}}
    protected void doPost(HttpServletRequest req,HttpServletResponse res)throws IOException,ServletException{
        if(!auth(req,res))return;
        String action=req.getParameter("action");
        try(Connection c=DB.getConnection()){
            if("employee".equals(action)){try(PreparedStatement p=c.prepareStatement("INSERT INTO employees(name,email,department) VALUES(?,?,?)")){p.setString(1,req.getParameter("name"));p.setString(2,req.getParameter("email"));p.setString(3,req.getParameter("department"));p.executeUpdate();}res.sendRedirect("employees");}
            else if("skill".equals(action)){try(PreparedStatement p=c.prepareStatement("INSERT INTO skills(name,category,description) VALUES(?,?,?)")){p.setString(1,req.getParameter("name"));p.setString(2,req.getParameter("category"));p.setString(3,req.getParameter("description"));p.executeUpdate();}res.sendRedirect("skills");}
            else if("assessment".equals(action)){try(PreparedStatement p=c.prepareStatement("INSERT INTO assessments(employee_id,skill_id,proficiency) VALUES(?,?,?) ON DUPLICATE KEY UPDATE proficiency=VALUES(proficiency),assessed_on=CURRENT_TIMESTAMP")){p.setInt(1,Integer.parseInt(req.getParameter("employee_id")));p.setInt(2,Integer.parseInt(req.getParameter("skill_id")));p.setString(3,req.getParameter("proficiency"));p.executeUpdate();}res.sendRedirect("assessments");}
            else res.sendError(400);
        }catch(SQLException|NumberFormatException e){throw new ServletException(e);}
    }
}
