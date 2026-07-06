package com.mycompany.prueba2.apache.modelo;

public class Usuario {
    
    private int id;
    private String nombre;
    private String clave;
    private Boolean activo;
    private String correo;
    private Rol rol;
    public Usuario() {
}
    
public Usuario(int id, String nombre, String clave, Boolean estado, String correo, Rol rol){
    this.id = id;
    this.nombre = nombre;
    this.clave = clave;
    this.correo = correo;
    this.activo = true;
    this.rol = rol;
   
}

public Usuario(String nombre, String clave) {
    this.nombre = nombre;
    this.clave = clave;
}

public int getId() {
    return id;
}

public void setId(int id){
    this.id = id;
}

public String getNombre(){
    return nombre;
}

public void setNombre(String nombre){
    this.nombre = nombre;
}

public String getClave() {
    return clave;
}

public void setClave(String clave) {
    this.clave = clave;
}
public Boolean isActive() { return this.activo;}
    
    public void setActivo(Boolean activo) { this.activo = activo;}
    
    public String getCorreo() { return correo;}
    
    public void setCorreo(String correo) {this.correo = correo;}
    
    public Rol getRol() { return rol;}
    
    public void setRol(Rol rol) {this.rol = rol;}
}
