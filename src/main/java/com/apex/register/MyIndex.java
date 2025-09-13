package com.apex.register;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/MyIndex")
public class MyIndex extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // helper to check empty
    private boolean isEmpty(String str) {
        return (str == null || str.trim().isEmpty());
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String uname = request.getParameter("uname");
        String pwd = request.getParameter("pass");
        String repwd = request.getParameter("rtpass");

        // -------- USER ID VALIDATIONS --------
        if (isEmpty(uname)) {
            out.print("<h2 style='color:red; font-size: 18px; font-weight: bold;'>HRMS_R0001: Please choose a user id for your account</h2>");
            RequestDispatcher rd = request.getRequestDispatcher("/Index.jsp");
            rd.include(request, response);
            return;
        }

        if (!uname.matches("^[A-Za-z][A-Za-z0-9_]*$")) {
            out.print("<h2 style='color:red; font-size: 18px; font-weight: bold;'>HRMS_R0002: User ID must start with a letter and can contain only letters, numbers, and underscores (_). Please enter a valid User ID.</h2>");
            RequestDispatcher rd = request.getRequestDispatcher("/Index.jsp");
            rd.include(request, response);
            return;
        }

        if (uname.length() < 6 || uname.length() > 15) {
            out.print("<h2 style='color:red; font-size: 18px; font-weight: bold;'>HRMS_R0003: The User ID must be 6 to 15 characters. Please check and enter a valid User ID.</h2>");
            RequestDispatcher rd = request.getRequestDispatcher("/Index.jsp");
            rd.include(request, response);
            return;
        }

        try {
        		Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/apex_reg", "root", "root");
            PreparedStatement ps = con.prepareStatement("SELECT uname FROM fullregister WHERE uname = ?"); 

            ps.setString(1, uname);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                out.print("<h2 style='color:red; font-size: 18px; font-weight: bold;'>HRMS_R0004: The User Id you provided has already been used. Please choose another User ID.</h2>");
                RequestDispatcher rd = request.getRequestDispatcher("/Index.jsp");
                rd.include(request, response);
                return;
            }

        } catch (Exception e) {
            e.printStackTrace();
            out.print("<h2 style='color:red; font-size: 18px; font-weight: bold;'>Error: Something went wrong while checking User ID.</h2>");
            RequestDispatcher rd = request.getRequestDispatcher("/Index.jsp");
            rd.include(request, response);
            return;
        }

        // -------- PASSWORD VALIDATIONS --------
        if (isEmpty(pwd)) {
            out.print("<h2 style='color:red; font-size: 18px; font-weight: bold;'>HRMS_R0005: Please choose a password for your account</h2>");
            RequestDispatcher rd = request.getRequestDispatcher("/Index.jsp");
            rd.include(request, response);
            return;
        }

        if (pwd.length() < 6 || pwd.length() > 15) {
            out.print("<h2 style='color:red; font-size: 18px; font-weight: bold;'>HRMS_R0006: The Password must be 6 to 15 characters. Please check and enter a valid Password.</h2>");
            RequestDispatcher rd = request.getRequestDispatcher("/Index.jsp");
            rd.include(request, response);
            return;
        }

        // -------- RETYPE PASSWORD VALIDATION --------
        if (!pwd.equals(repwd)) {
            out.print("<h2 style='color:red; font-size: 18px; font-weight: bold;'>HRMS_R0007: The Confirm Password must be identical to the Password.</h2>");
            RequestDispatcher rd = request.getRequestDispatcher("/Index.jsp");
            rd.include(request, response);
            return;
        }

        // ✅ If all validations pass → save values in session & go to BasicDetail.jsp
        request.getSession().setAttribute("uname", uname);
        request.getSession().setAttribute("pass", pwd);

        RequestDispatcher rd = request.getRequestDispatcher("/BasicDetail.jsp");
        rd.forward(request, response);
    }
}
