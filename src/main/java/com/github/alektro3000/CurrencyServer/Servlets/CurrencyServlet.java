package com.github.alektro3000.CurrencyServer.Servlets;


import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CurrencyServlet extends HttpServlet {
    protected void writeError(HttpServletResponse resp, int errorCode , String message ) throws IOException {

        resp.setStatus(errorCode);
        resp.setContentType("application/json");
        try(var writer = resp.getWriter())
        {
            writer.println("{\"message\":\""+message+"\"}");
        }
    }

}
