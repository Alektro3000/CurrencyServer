package com.github.alektro3000.CurrencyServer.Servlets;

import com.github.alektro3000.CurrencyServer.Dao.Currency.Currency;
import com.github.alektro3000.CurrencyServer.Dao.Currency.CurrencyDao;
import com.github.alektro3000.CurrencyServer.Dao.DaoException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/currency/*")
public class GetCurrency extends CurrencyServlet  {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        String input = req.getPathInfo(); // e.g. "/123"
        if(input == null || input.length() < 2  || input.length() > 4)
        {
            writeError(resp, HttpServletResponse.SC_BAD_REQUEST, "No currency provided");
            return;
        }
        input = input.substring(1);


        try(var writer = resp.getWriter()) {

            var instance = CurrencyDao.getInstance();
            var optionalCurrency = instance.getByCode(input);
            if(optionalCurrency.isEmpty())
            {
                writeError(resp, 404, "No Currency with code " + input + " was found");
                return;
            }
            resp.setContentType("application/json");

            writer.println(optionalCurrency.get());

            resp.setStatus(200);
        } catch (IOException | DaoException e) {
            writeError(resp, 500, "Internal Server Error");
        }
    }
}
