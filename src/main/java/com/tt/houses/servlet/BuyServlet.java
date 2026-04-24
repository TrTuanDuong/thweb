package com.tt.houses.servlet;

import com.tt.houses.dao.DatabaseManager;
import com.tt.houses.dao.HouseDao;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "BuyServlet", urlPatterns = { "/buy" })
public class BuyServlet extends HttpServlet {
    private final HouseDao houseDao = new HouseDao();

    @Override
    public void init() {
        DatabaseManager.initialize();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String id = request.getParameter("id");

        if (id != null && !id.isBlank()) {
            try {
                houseDao.buy(id.trim());
            } catch (Exception ex) {
                throw new ServletException("Loi khi mua nha", ex);
            }
        }

        response.sendRedirect(request.getContextPath() + "/index.jsp");
    }
}
