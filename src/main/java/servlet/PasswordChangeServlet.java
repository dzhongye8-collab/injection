package servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import bean.Customer;
import dao.DAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/password-change")
public class PasswordChangeServlet
        extends HttpServlet {

    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {

            request.setCharacterEncoding("UTF-8");

            HttpSession session =
                    request.getSession();

            Customer user =
                (Customer)session.getAttribute(
                    "user"
                );

            String password =
                request.getParameter(
                    "password"
                );
            DAO dao = new DAO();
            Connection con =
            	    dao.getConnection();

            PreparedStatement st =
                con.prepareStatement(
                    "update customer "
                  + "set password=? "
                  + "where id=?"
                );

            st.setString(1, password);
            st.setInt(2, user.getId());

            st.executeUpdate();

            st.close();
            con.close();

            response.setContentType(
                "text/html; charset=UTF-8"
            );

            response.getWriter().println(
                "<h1>パスワード変更完了</h1>"
            );

        } catch(Exception e) {
            throw new ServletException(e);
        }
    }
}

