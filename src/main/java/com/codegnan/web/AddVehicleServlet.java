package com.codegnan.web;

import java.io.IOException;

import com.codegnan.model.Vehicle;
import com.codegnan.service.VehicleService;
import com.codegnan.service.VehicleServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/add-vehicle")
public class AddVehicleServlet extends HttpServlet {

    private VehicleService service = new VehicleServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("add-vehicle.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        Vehicle v = new Vehicle();
        v.setVehicleNumber(req.getParameter("vehicleNumber"));
        v.setVehicleType(req.getParameter("vehicleType"));
        v.setModel(req.getParameter("model"));
        v.setOwnerName(req.getParameter("ownerName"));
        v.setPrice(Double.parseDouble(req.getParameter("price")));

        service.addVehicle(v);
        resp.sendRedirect("vehicles");
    }
}
