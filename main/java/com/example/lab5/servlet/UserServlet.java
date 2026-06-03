
package com.example.lab5.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.example.lab5.dao.UserDAO;
import com.example.lab5.entity.User;
import com.example.lab5.utils.ValidationUtils;

@WebServlet({
        "/user/index",
        "/user/create",
        "/user/update",
        "/user/delete",
        "/user/edit"
})
public class UserServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDAO dao = new UserDAO();

    @Override
    protected void service(HttpServletRequest req,
                           HttpServletResponse resp)
            throws ServletException, IOException {

        String uri = req.getRequestURI();

        User form = new User();

        try {

            if (uri.contains("/edit")) {

                String id = req.getParameter("id");

                form = dao.findById(id);

            }

            else if (uri.contains("/create")) {

                User user = readForm(req);

                if (ValidationUtils.isValidEmail(user.getEmail())) {

                    dao.create(user);

                    req.setAttribute("message",
                            "Thêm thành công!");

                } else {

                    req.setAttribute("message",
                            "Email không hợp lệ!");
                }
            }

            else if (uri.contains("/update")) {

                User user = readForm(req);

                dao.update(user);

                form = user;

                req.setAttribute("message",
                        "Cập nhật thành công!");
            }

            else if (uri.contains("/delete")) {

                String id = req.getParameter("id");

                dao.delete(id);

                req.setAttribute("message",
                        "Xóa thành công!");
            }

        } catch (Exception e) {

            e.printStackTrace();

            req.setAttribute("message",
                    "Lỗi: " + e.getMessage());
        }

        List<User> items = dao.findAll();

        System.out.println("Tong User = " + items.size());

        req.setAttribute("form", form);
        req.setAttribute("items", items);

        req.getRequestDispatcher("/views/user.jsp")
           .forward(req, resp);
    }

    private User readForm(HttpServletRequest req) {

        User user = new User();

        user.setId(req.getParameter("id"));
        user.setPassword(req.getParameter("password"));
        user.setFullname(req.getParameter("fullname"));
        user.setEmail(req.getParameter("email"));

        String admin = req.getParameter("admin");

        user.setAdmin("true".equals(admin));

        return user;
    }
}
