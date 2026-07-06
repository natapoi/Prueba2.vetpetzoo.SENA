
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset=UTF-8">
        <title>Registro de Usuarios</title>
    </head>
    <body>
        <h1>Formulario de registro</h1>
        
        <form action="UsuarioServlet" method="post">
         
            <input type="hidden" name="accion" value="guardar">
            
            <label>Nombre:</label>
            
            <input type="text" name="nombre" required
            <br><br>
            
            <label>Clave:</label> 
            <input type="text" name="clave" required
            <br><br>
            
            <button type="summit">
                Guardar Usuario
            </button>
        </form>
        <br>
        <a href="UsuarioServlet?accion=listar">
            Ver lista de usuarios
        </a>
    </body>
</html>
