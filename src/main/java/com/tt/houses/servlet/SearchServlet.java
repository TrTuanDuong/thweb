package com.tt.houses.servlet;

import com.tt.houses.dao.DatabaseManager;
import com.tt.houses.dao.HouseDao;
import com.tt.houses.model.House;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "SearchServlet", urlPatterns = { "/search" })
public class SearchServlet extends HttpServlet {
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
        String address = request.getParameter("address");
        String area = request.getParameter("area");
        String type = request.getParameter("type");

        HttpSession session = request.getSession();
        session.setAttribute("searchId", safeValue(id));
        session.setAttribute("searchAddress", safeValue(address));
        session.setAttribute("searchArea", safeValue(area));
        session.setAttribute("searchType", safeValue(type));

        try {
            List<House> houses = houseDao.search(id, address, area, type);
            request.setAttribute("houses", houses);
            request.getRequestDispatcher("/results.jsp").forward(request, response);
        } catch (Exception ex) {
            throw new ServletException("Loi khi tim kiem nha", ex);
        }
    }

    private String safeValue(String value) {
        return value == null ? "" : value.trim();
    }
}
