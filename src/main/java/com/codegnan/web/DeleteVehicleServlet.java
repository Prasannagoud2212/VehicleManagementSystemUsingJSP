package com.codegnan.web;

import java.io.IOException;

import com.codegnan.service.VehicleService;
import com.codegnan.service.VehicleServiceImpl;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/delete-vehicle")
public class DeleteVehicleServlet extends HttpServlet {

    private VehicleService service = new VehicleServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        service.deleteVehicle(
                Integer.parseInt(req.getParameter("vehicleId")));
        resp.sendRedirect("vehicles");
    }
}