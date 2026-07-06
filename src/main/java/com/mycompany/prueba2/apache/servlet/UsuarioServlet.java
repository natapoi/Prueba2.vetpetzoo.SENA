
package com.mycompany.prueba2.apache.servlet;

import com.mycompany.prueba2.apache.dao.UsuarioDAO;
import com.mycompany.prueba2.apache.modelo.Usuario;
import com.mycompany.prueba2.apache.modelo.Rol;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletException;
import java.io.IOException;


@WebServlet("/UsuarioServlet")

public class UsuarioServlet extends HttpServlet {
    
    private final UsuarioDAO dao = new UsuarioDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        String accion = request.getParameter("accion");
        
        if (accion == null) {
            response.sendRedirect("index.jsp");
            return;
        }
        
        switch (accion) {
        
            case "listar":
         
         request.setAttribute("listarUsuarios", dao.listar());
         
         request.getRequestDispatcher("listar.jsp")
                 .forward(request, response);
         break;
         
         case "editar":
         
         int idEditar =
                 Integer.parseInt(request.getParameter("id"));
         break;
         
         case "eliminar":
         
         int idEliminar =
                 Integer.parseInt(request.getParameter("id"));
         
         dao.eliminar(idEliminar);
         response.sendRedirect (
         "UsuarioServlet?accion=listar");
         break;
         
         default:
         
         response.sendRedirect("index.jsp");
         break;
         
    }
    }
        
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
       
        request.setCharacterEncoding("UTF-8");
        
        String accion = request.getParameter("accion");
        
        if (accion == null) {
            response.sendRedirect("index.jsp");
            return;
        }
        
       switch (accion) {
           case "guardar":
           String nombre =
                   request.getParameter("nombre");
           
           String clave =
                   request.getParameter("clave");
           String correo =
                   request.getParameter("correo");
           
           Usuario nuevoUsuario =
                   new Usuario();
                   nuevoUsuario.setNombre(nombre);
                   nuevoUsuario.setClave(clave);
                   nuevoUsuario.setCorreo(correo);
                   nuevoUsuario.setActivo(true);
                   nuevoUsuario.setRol(Rol.CLIENTE);
                   
           
           dao.insertar(nuevoUsuario);
           
           response.sendRedirect("UsuarioServlet?accion=listar");
           break;
           
           case "actualizar":
               
               int id = 
                       Integer.parseInt(
                       request.getParameter("id")
                       );
               String nombreAct=
                       request.getParameter("nombre");
               String claveAct=
                       request.getParameter("clave");
               String correoAct=
                       request.getParameter("correo");
               Boolean isActive=
                       Boolean.parseBoolean(request.getParameter("activo"));
               Rol rolActive=
                       Rol.valueOf(request.getParameter("rol"));
               
               Usuario usuarioActualizado =
                       new Usuario(
                       id,
                       nombreAct,
                       claveAct,
                       isActive,
                       correoAct,
                       rolActive);
               dao.actualizar(usuarioActualizado);
               
               response.sendRedirect(
               "UsuarioServlet?accion=listar");
               
               break;
               
               default:
               
               response.sendRedirect("index.jsp");
               break;
               
               
           
           
       }
        
        
    }
    }
   
    
    
    

