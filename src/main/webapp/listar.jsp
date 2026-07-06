
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import ="java.util.List"%>
<%@page import ="com.mycompany.prueba2.apache.modelo.Usuario"%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset=UTF-8">
        <title>Lista de Usuarios</title>
    </head>
    <body>
        <h1>Usuarios registrados</h1>
        <a href="index.jsp">Nuevo usuario</a>
        <br><br>
        <% List<Usuario> lista =
                (List<Usuario>) request.getAttribute("listarUsuarios");
                 
                if (lista !=null && !lista.isEmpty()) {
        %>
        <table border="1" cellpadding="8" >
            <tr>
                <th>Id</th>
                <th>nombre</th>
                <th>clave</th>
                <th>correo</th>
                <th>Acciones</th>  
            </tr>
            
            <%
                for (Usuario u : lista) {
            %>
            
            <tr>
                <td><%= u.getId()%></td>
                
                <td><%= u.getNombre()%></td>
                
                <td><%= u.getClave()%></td>
                
                <<td><%= u.getCorreo()%></td>
                
                <td>
                    <a href="UsauroServlet?accion=editar&id=<%= u.getId()%>">
                    Editar
                    </a>
                    
                    <a href="UsuarioServlet?accion=eliminar&id=<%= u.getId()%>"
                       onclick="return confirm('¿Desea eliminar este usuario?');">
                    Eliminar
                    </a>
                </td>
            </tr>
            
            <%
                }
            %>
        </table>
         <%
                } else {
         %>
         
         <p> No hya usuarios registrados.</p>
         
         <%
             }
         %>
         
    </body>

</html>
