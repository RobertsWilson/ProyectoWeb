package org.ies63.progI;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class HelloServlet extends HttpServlet {

    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

        req.setAttribute("mensaje", "Hola desde el Servlet");
        req.setAttribute("fecha", new java.util.Date());

        RequestDispatcher rd = req.getRequestDispatcher("/hello.jsp");
        rd.forward(req, res);

    }

}
