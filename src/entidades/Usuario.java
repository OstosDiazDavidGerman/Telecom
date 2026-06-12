/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

public class Usuario {
    private int idUsuario;
    private String nombreUsuario;
    private String contraseña;
    private String rol; 
    private boolean activo; // <<== NUEVO CAMPO

    // Constructor para INSERTAR (El activo se asume TRUE en la DB)
    public Usuario(String nombreUsuario, String contraseña, String rol) {
        this.nombreUsuario = nombreUsuario;
        this.contraseña = contraseña;
        this.rol = rol;
        this.activo = true; // Valor por defecto en Java
    }

    // Constructor para CONSULTAR (Listar Todos)
    public Usuario() {}

    // Constructor completo (para actualizar)
    public Usuario(int idUsuario, String nombreUsuario, String contraseña, String rol, boolean activo) {
        this.idUsuario = idUsuario;
        this.nombreUsuario = nombreUsuario;
        this.contraseña = contraseña;
        this.rol = rol;
        this.activo = activo; // <<== INCLUIR ACTIVO
    }

    // --- Getters y Setters ---
    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }
    public String getNombreUsuario() { return nombreUsuario; }
    public String getContraseña() { return contraseña; }
    public String getRol() { return rol; }
    public boolean isActivo() { return activo; } // Getter para boolean es 'is'
    public void setActivo(boolean activo) { this.activo = activo; } // Setter para el mapeo del ResultSet
    public void setNombreUsuario(String nombreUsuario) { 
    this.nombreUsuario = nombreUsuario; 
}

// Y lo mismo para la Contraseña:
public void setContraseña(String contraseña) { // O setContrasenia si usas la 'ñ'
    this.contraseña = contraseña;
}
public void setRol(String nombreUsuario) { 
    this.rol = rol; 
}

    @Override
    public String toString() {
        String estado = activo ? "ACTIVO" : "INACTIVO";
        return String.format("ID: %d | Usuario: %s | Rol: %s | Estado: %s", 
            idUsuario, nombreUsuario, rol, estado);
    }
}