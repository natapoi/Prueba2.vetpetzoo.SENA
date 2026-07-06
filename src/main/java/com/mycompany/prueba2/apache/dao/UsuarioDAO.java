
package com.mycompany.prueba2.apache.dao;

import com.mycompany.prueba2.apache.conexion.ConexionBD;
import com.mycompany.prueba2.apache.modelo.Usuario;
import com.mycompany.prueba2.apache.modelo.Rol;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;



public class UsuarioDAO {
    
    public void insertar(Usuario usuario) {
        
        String sql = "INSERT INTO usuario (nombre, clave, correo) VALUES (?,?,?)";
        
        try (Connection con = ConexionBD.obtenerConexion();
                PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, usuario.getNombre());
            
            ps.setString(2, usuario.getClave());
            ps.setString(3, usuario.getCorreo());
            
            ps.executeUpdate();
        } catch (SQLException e) {
            
            e.printStackTrace();
            
        }
    }
    
    public List<Usuario> listar() {
       
        List<Usuario> lista = new ArrayList<>();
        
        String sql = "SELECT * FROM usuario";
        
        try (Connection con = ConexionBD.obtenerConexion();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                
                Usuario usuario = new Usuario();
                
                usuario.setId(rs.getInt("id"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setClave(rs.getString("clave"));
                usuario.setCorreo(rs.getString("correo"));
                usuario.setActivo(rs.getBoolean("activo"));
                usuario.setRol(Rol.valueOf(rs.getString("rol")));
                
                String rolDb= rs.getString("rol");
                if (rolDb != null && !rolDb.isEmpty()) {
                    usuario.setRol(Rol.valueOf(rolDb));
                }
                lista.add(usuario);
               
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return lista;
        
         }
    
    public Usuario buscarPorId( int id) {
        
        Usuario usuario = null;
        
        String sql = "SELECT * FROM usuario WHERE id = ?";
        
        try (Connection con = ConexionBD.obtenerConexion();
                PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1,id);
            ResultSet rs =ps.executeQuery();
            
            if (rs.next()) {
                
                usuario = new Usuario();
               
                usuario.setNombre(rs.getString("nombre"));
                usuario.setClave(rs.getString("clave"));
                usuario.setCorreo(rs.getString("correo"));
                usuario.setId(rs.getInt("id"));
                usuario.setActivo(rs.getBoolean("activo"));
                usuario.setRol(Rol.valueOf(rs.getString("rol")));
                
                
                
            }
   
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return usuario;
    }
    public void actualizar(Usuario usuario) {
        String sql = "UPDATE usuario SET nombre = ?, clave = ?, correo = ?, estado = ?, rol = ? WHERE id =?";
        
        try (Connection con =ConexionBD.obtenerConexion();
                PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1,usuario.getNombre());
            ps.setString(2, usuario.getClave());
            ps.setString(4, usuario.getCorreo());
            ps.setInt(3, usuario.getId());
            ps.setBoolean(5, usuario.isActive());
            ps.setString(6, usuario.getRol().name());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void eliminar(int id) {
        String sql ="DELETE FROM usuario WHERE id = ? ";
        
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            
            ps.executeUpdate();
        } catch (SQLException e) {
                e.printStackTrace();
                }
    }
    
}

