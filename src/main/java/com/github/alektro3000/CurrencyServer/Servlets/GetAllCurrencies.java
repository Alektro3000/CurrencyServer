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
import java.util.ArrayList;
import java.util.List;

@WebServlet("/currencies")
public class GetAllCurrencies extends CurrencyServlet  {

    private static final List<String> requiredFields = List.of("name", "code", "sign");

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        try(var writer = resp.getWriter()) {
            var instance = CurrencyDao.getInstance();
            var list = instance.getAll().stream().map(Currency::toString).toList();

            String output = String.join(",", list);

            resp.setContentType("application/json");

            writer.println("[" + output + "]");

            resp.setStatus(200);
        } catch (IOException | DaoException e) {
            writeError(resp, 500, "Internal Server Error");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        try(var writer = resp.getWriter()) {
            var paramList = new ArrayList<String>(3);
            req.getParameterNames().asIterator().forEachRemaining(paramList::add);

            if(!paramList.containsAll(requiredFields))
            {
                writeError(resp, HttpServletResponse.SC_BAD_REQUEST, "Missing required parameters");
                return;
            }

            var currency = new Currency(
                    req.getParameter("name"),
                    req.getParameter("code"),
                    req.getParameter("sign"));

            var optionalCurrency = CurrencyDao.getInstance().insert(currency);
            if(optionalCurrency.isEmpty())
            {
                writeError(resp, 409, "This currency already exists");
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
