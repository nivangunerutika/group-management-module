package com.servlet;
import com.dao.GroupDAO;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/toggleStatus")
public class ToggleGroupStatusServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            boolean status = Boolean.parseBoolean(req.getParameter("status"));
            new GroupDAO().updateStatus(id, status);
            res.sendRedirect("manageGroups.jsp");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}