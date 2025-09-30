package DB;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List; 

public class DBServlet extends HttpServlet { 

    private DBHelper dbHelper; 

    @Override
    public void init() throws ServletException {
        super.init();
        try {
            dbHelper = new DBHelper(); 
        } catch (RuntimeException ex) {
             throw new ServletException(ex);
        }
    }
    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        
        ResultSet DatosEmpleados;
        try {
             DatosEmpleados = dbHelper.getEmpleadosResultSet();
        } catch (RuntimeException ex) {
             throw new ServletException(ex); 
        }

        try (PrintWriter out = response.getWriter()) {
           
            out.println("<!DOCTYPE html><html><head>");
            out.println("<title>Tabla Empleados</title>");
            out.println("<style>table, th, td { border: 1px solid black; }</style>");
            out.println("</head><body>");
            out.println("<h1>Lista Empleados</h1>"); 
            out.println("<table>");
            out.println(" <tr>");
            out.println("<th>ID</th>");
            out.println("<th>Nombre</th>");
            out.println("<th>Departamento</th>");
            out.println("</tr>");

            try {
                while (DatosEmpleados.next()) {
                    out.println(" <tr>");
                    out.println("<td>" + DatosEmpleados.getInt("id") + "</td>");
                    out.println("<td>" + DatosEmpleados.getString("nombre") + "</td>");
                    out.println("<td>" + DatosEmpleados.getString("departamento") + "</td>");
                    out.println("</tr>");
                }
            } catch (SQLException ex) {
                 throw new ServletException(ex); 
            }
            out.println("</table>");
            out.println("</body></html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
    
    @Override
    public void destroy() {
        if (dbHelper != null) {
            try {
                // Cierra la conexión al finalizar el Servlet
                dbHelper.close(); 
            } catch (SQLException e) {
                // El error de cierre solo se imprime en el log del servidor.
                System.err.println("Error al cerrar la conexión: " + e.getMessage());
            }
        }
        super.destroy();
    }
    
    @Override
    public String getServletInfo() {
        return "Muestra solo la tabla de empleados.";
    }// </editor-fold>
}