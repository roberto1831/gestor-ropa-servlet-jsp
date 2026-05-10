package org.espe.controller;

import org.espe.model.Ropa;
import org.espe.model.RopaDAO;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/RopaController") // Asegura que la URL sea la correcta
public class RopaController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        RopaDAO ropaDAO = new RopaDAO();
        List<Ropa> listaRopa = ropaDAO.listarRopa();

        // Verificación en consola
        System.out.println("Lista de ropa obtenida: " + listaRopa);

        request.setAttribute("listaRopa", listaRopa);
        request.getRequestDispatcher("view/ropa.jsp").forward(request, response);
    }
}
