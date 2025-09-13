package com.apex.register;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.regex.Pattern;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/MyBasics")
public class MyBasics extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Regex Patterns
    private static final Pattern NAME_START_LETTER = Pattern.compile("^[A-Za-z][A-Za-z0-9 _-]*$");
    private static final Pattern NAME_ALLOWED = Pattern.compile("^[A-Za-z0-9 _-]*$");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    
    private boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String fname = request.getParameter("fname");
        String mname = request.getParameter("mname");
        String lname = request.getParameter("lname");
        String email = request.getParameter("email");

        // ---------- First Name Validations ----------
        if (isEmpty(fname)) {
            sendError(out, request, response, "HRMS_R0009: Please specify First Name.");
            return;
        }
        if (!NAME_START_LETTER.matcher(fname).matches()) {
            sendError(out, request, response, "HRMS_R0010: First Name must start with a letter. It can contain only letters, numbers, Spaces, Hyphens (-), Underscores (_). Please enter a valid First Name.");
            return;
        }
        if (fname.length() < 2) {
            sendError(out, request, response, "HRMS_R0011: The First Name is less than 2 characters. Please Check and enter a valid First Name.");
            return;
        }

        // ---------- Middle Name Validations ----------
        if (!isEmpty(mname) && !NAME_ALLOWED.matcher(mname).matches()) {
            sendError(out, request, response, "HRMS_R0012: Middle Name can contain only letters, numbers, Spaces, Hyphens (-), Underscores (_). Please enter a valid Middle Name.");
            return;
        }

        // ---------- Last Name Validations ----------
        if (isEmpty(lname)) {
            sendError(out, request, response, "HRMS_R0013: Please specify Last Name.");
            return;
        }
        if (!NAME_START_LETTER.matcher(lname).matches()) {
            sendError(out, request, response, "HRMS_R0014: Last Name must start with a letter. It can contain only letters, numbers, Spaces, Hyphens (-), Underscores (_). Please enter a valid Last Name.");
            return;
        }
        if (lname.length() < 2) {
            sendError(out, request, response, "HRMS_R0015: The Last Name is less than 2 characters. Please Check and enter a valid Last Name.");
            return;
        }

        // ---------- Email Address Validations ----------
        if (isEmpty(email)) {
            sendError(out, request, response, "HRMS_R0016: Please specify Email Address.");
            return;
        }
        if (email.length() > 50 || !EMAIL_PATTERN.matcher(email).matches()) {
            sendError(out, request, response, "HRMS_R0017: Invalid Address. For eg: a@b.com");
            return;
        }

        // If all validations pass
        HttpSession session = request.getSession();
        session.setAttribute("fname", fname);
        session.setAttribute("mname", mname);
        session.setAttribute("lname", lname);
        session.setAttribute("email", email);
        
        RequestDispatcher rd = request.getRequestDispatcher("/Address.jsp");
        rd.forward(request, response);
    }

    private void sendError(PrintWriter out, HttpServletRequest request, HttpServletResponse response, String message)
            throws ServletException, IOException {
        out.print("<h2 style='color:red; font-size: 18px; font-weight: bold;'>" + message + "</h2>");
        RequestDispatcher rd = request.getRequestDispatcher("/BasicDetail.jsp"); // go back to form
        rd.include(request, response);
    }
}

