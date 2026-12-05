package com.example.studentapi;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * curl -i <a href="http://localhost:8080/student-api/api/students">...</a>
 *
 * http://localhost:8080/student-api/api/students
 * │      │         │    │            │
 * │      │         │    │            └─ servlet path
 * │      │         │    │
 * │      │         │    └─ context path
 * │      │         │
 * │      │         └─ port
 * │      │
 * │      └─ host
 * │
 * └─ scheme
 */
@WebServlet("/api/students")
public class StudentServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String json = """
                [
                  {
                    "id": 1,
                    "firstName": "Alice",
                    "lastName": "Martin",
                    "email": "alice@example.com"
                  },
                  {
                    "id": 2,
                    "firstName": "Captain",
                    "lastName": "Falcon",
                    "email": "captain@example.com"
                  }
                ]
                """;
        System.out.println("--- Incoming request ---");
        System.out.println("Method: " + req.getMethod());
        System.out.println("URI: " + req.getRequestURI());
        System.out.println("Context path: " + req.getContextPath());
        System.out.println("Servlet path: " + req.getServletPath());

        resp.setStatus(HttpServletResponse.SC_OK);
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        resp.getWriter().write(json);
    }
}
