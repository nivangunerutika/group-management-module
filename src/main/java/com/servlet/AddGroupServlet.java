package com.servlet;
import com.dao.GroupDAO;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/addGroup")
public class AddGroupServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        String groupName = req.getParameter("groupName");
        try {
            GroupDAO dao = new GroupDAO();
            if (groupName == null || groupName.trim().isEmpty()) {
                req.setAttribute("msg", "Group name cannot be empty");
            } else if (dao.groupExists(groupName)) {
                req.setAttribute("msg", "Group already exists");
            } else {
                dao.addGroup(groupName);
                req.setAttribute("msg", "Group added successfully");
            }
            req.getRequestDispatcher("addGroup.jsp").forward(req, res);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}