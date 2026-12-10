package murach.email;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import murach.dao.UserDAO;
import murach.model.User;

public class EmailListServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String url = "/views/email/index.jsp";

        // get current action
        String action = request.getParameter("action");
        if (action == null) {
            action = "join"; // default action
        }

        // perform action and set URL to appropriate page
        if (action.equals("join")) {
            url = "/views/email/index.jsp";
        } else if (action.equals("add")) {
            // get parameters from the request
            String firstName = getTrimmedParam(request, "firstName");
            String lastName = getTrimmedParam(request, "lastName");
            String email = getTrimmedParam(request, "email");

            // store data in User object
            User user = new User(firstName, lastName, email);

            // validate the parameters
            String message;
            if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty()) {
                message = "Please fill out all three text boxes.";
                url = "/views/email/index.jsp";
            } else if (UserDAO.emailExists(user.getEmail())) {
                message = "This email address already exists.<br>"
                        + "Please enter another email address.";
                url = "/views/email/index.jsp";
            } else {
                int rows = UserDAO.insert(user);
                if (rows > 0) {
                    message = "";
                    url = "/views/email/thanks.jsp";
                } else {
                    message = "Could not save user to the database.<br>"
                            + "Please check your PostgreSQL connection.";
                    url = "/views/email/index.jsp";
                }
            }

            request.setAttribute("user", user);
            request.setAttribute("message", message);
        }

        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

    private String getTrimmedParam(HttpServletRequest request, String name) {
        String value = request.getParameter(name);
        return value != null ? value.trim() : "";
    }
}
