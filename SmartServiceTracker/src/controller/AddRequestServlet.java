package src.controller;

import src.model.*;
import src.util.FileUtil;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/AddRequestServlet")
public class AddRequestServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Get form data
        String description = request.getParameter("description");

        // 2. Load existing requests
        List<ServiceRequest> requestList = FileUtil.loadFromFile();

        // 3. Create new request and add to list
        ServiceRequest newRequest = new ServiceRequest(description);
        requestList.add(newRequest);

        // 4. Save to file
        FileUtil.saveToFile(requestList);

        // 5. Redirect to home
        response.sendRedirect("index.jsp");
    }
}