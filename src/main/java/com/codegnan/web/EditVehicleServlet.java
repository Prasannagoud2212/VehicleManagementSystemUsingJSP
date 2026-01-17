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

@WebServlet("/edit-vehicle")
public class EditVehicleServlet extends HttpServlet {

    private VehicleService service = new VehicleServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int vehicleId = Integer.parseInt(req.getParameter("vehicleId"));
        req.setAttribute("vehicle", service.getVehicle(vehicleId));
        req.getRequestDispatcher("edit-vehicle.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        Vehicle v = new Vehicle(
                Integer.parseInt(req.getParameter("vehicleId")),
                req.getParameter("vehicleNumber"),
                req.getParameter("vehicleType"),
                req.getParameter("model"),
                req.getParameter("ownerName"),
                Double.parseDouble(req.getParameter("price"))
        );

        service.updateVehicle(v);
        resp.sendRedirect("vehicles");
    }
}