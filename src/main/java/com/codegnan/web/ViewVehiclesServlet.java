package com.codegnan.web;

import java.io.IOException;

import com.codegnan.service.VehicleService;
import com.codegnan.service.VehicleServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/vehicles")
public class ViewVehiclesServlet extends HttpServlet {

    private VehicleService service = new VehicleServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setAttribute("vehicles", service.getAllVehicles());
        req.getRequestDispatcher("vehicles.jsp").forward(req, resp);
    }
}
