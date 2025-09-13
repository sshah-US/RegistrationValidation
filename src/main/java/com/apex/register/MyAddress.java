package com.apex.register;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/MyAddress")
public class MyAddress extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        HttpSession session = request.getSession();

        // Get previous stored session values
        String uname = (String) session.getAttribute("uname");
        String pwd   = (String) session.getAttribute("pass");
        String fname = (String) session.getAttribute("fname");
        String mname = (String) session.getAttribute("mname");
        String lname = (String) session.getAttribute("lname");
        String email = (String) session.getAttribute("email");

        // Get new values
        String address = request.getParameter("address");
        String city    = request.getParameter("city");
        String state   = request.getParameter("state");
        String country = request.getParameter("country");
        String zipcode = request.getParameter("zipcode");

        // ==== VALIDATIONS ====
        if (isEmpty(address)) {
            error(out, request, response, "HRMS_R0016: Please specify Address.", "/Address.jsp");
            return;
        }

        if (isEmpty(city)) {
            error(out, request, response, "HRMS_R0017: Please specify City.", "/Address.jsp");
            return;
        }
        if (!city.matches("^[A-Za-z][A-Za-z0-9 _-]*$")) {
            error(out, request, response, "HRMS_R0018: City can contain only letters, numbers, Spaces, Hyphens (-), underscores (_).", "/Address.jsp");
            return;
        }

        if (isEmpty(state)) {
            error(out, request, response, "HRMS_R0019: State is required. Please select one from the list.", "/Address.jsp");
            return;
        }

        if (isEmpty(country)) {
            error(out, request, response, "HRMS_R0020: Country is required. Please select one from the list.", "/Address.jsp");
            return;
        }

        if (isEmpty(zipcode)) {
            error(out, request, response, "HRMS_R0021: Please specify valid zip code.", "/Address.jsp");
            return;
        }
        zipcode = zipcode.replaceAll("\\D", ""); // remove non-digits
        if (!zipcode.matches("^[0-9]{5}$")) {
            error(out, request, response, "HRMS_R0022: Zip Code must be 5 digits. Please enter a valid Zip Code.", "/Address.jsp");
            return;
        }

        // If all validations pass → store into DB
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/apex_reg", "root", "root");

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO fullregister(uname,pwd,fname,mname,lname,email,address,city,state,country,zipcode) VALUES (?,?,?,?,?,?,?,?,?,?,?)");

            ps.setString(1, uname);
            ps.setString(2, pwd);
            ps.setString(3, fname);
            ps.setString(4, mname);
            ps.setString(5, lname);
            ps.setString(6, email);
            ps.setString(7, address);
            ps.setString(8, city);
            ps.setString(9, state);
            ps.setString(10, country);
            ps.setString(11, zipcode);

            int i = ps.executeUpdate();

            if (i > 0) {
                out.print("<h2 style='color:green; font-size: 18px; font-weight: bold;'>"
                        + "Congratulations !!! <br/> You have successfully registered with us."
                        + "</h2>");
            } else {
                out.print("<h2 style='color:red; font-size: 18px; font-weight: bold;'>"
                        + "User not registered due to some error."
                        + "</h2>");
            }

            RequestDispatcher rd = request.getRequestDispatcher("/Success.jsp");
            rd.include(request, response);

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            out.print("<h2 style='color:red; font-size: 18px; font-weight: bold;'>"
                    + "Exception Occurred: " + e.getMessage()
                    + "</h2>");
            RequestDispatcher rd = request.getRequestDispatcher("/Success.jsp");
            rd.include(request, response);
        }
    }

    
    private void error(PrintWriter out, HttpServletRequest request, HttpServletResponse response,
            String message, String page) throws ServletException, IOException {
        out.print("<h2 style='color:red; font-size: 18px; font-weight: bold;'>" + message + "</h2>");
        RequestDispatcher rd = request.getRequestDispatcher(page);
        rd.include(request, response);
    }
}
