/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;


import java.util.Date;


public class Reclamo {
    private int idReclamo;
    private String idCliente; 
    private int idAreaAsignada;
    private int idUsuarioAsignado; 
    private String tipo;
    private String descripcion;
    private String canalIngreso;
    private Date fechaRegistro;
    private String estado;
    
    // Constructor para REGISTRAR un nuevo reclamo (6 parámetros de entrada)
    public Reclamo(String idCliente, int idAreaAsignada, int idUsuarioAsignado, String tipo, String descripcion, String canalIngreso) {
        this.idCliente = idCliente;
        this.idAreaAsignada = idAreaAsignada;
        this.idUsuarioAsignado = idUsuarioAsignado;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.canalIngreso = canalIngreso;
        // La fecha, estado e ID se asignan en la base de datos o en el repository
    }

    // Constructor completo (por si haces consulta, aunque no se usa en esta evidencia)
    public Reclamo(int idReclamo, String idCliente, int idAreaAsignada, int idUsuarioAsignado, String tipo, String descripcion, String canalIngreso, Date fechaRegistro, String estado) {
        this.idReclamo = idReclamo;
        this.idCliente = idCliente;
        this.idAreaAsignada = idAreaAsignada;
        this.idUsuarioAsignado = idUsuarioAsignado;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.canalIngreso = canalIngreso;
        this.fechaRegistro = fechaRegistro;
        this.estado = estado;
    }
    
    // --- Getters y Setters ---
    public int getIdReclamo() { return idReclamo; }
    public void setIdReclamo(int idReclamo) { this.idReclamo = idReclamo; }
    public String getIdCliente() { return idCliente; }
    public void setIdCliente(String idCliente) { this.idCliente = idCliente; }
    public int getIdAreaAsignada() { return idAreaAsignada; }
    public void setIdAreaAsignada(int idAreaAsignada) { this.idAreaAsignada = idAreaAsignada; }
    public int getIdUsuarioAsignado() { return idUsuarioAsignado; }
    public void setIdUsuarioAsignado(int idUsuarioAsignado) { this.idUsuarioAsignado = idUsuarioAsignado; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getCanalIngreso() { return canalIngreso; }
    public void setCanalIngreso(String canalIngreso) { this.canalIngreso = canalIngreso; }
    public Date getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(Date fechaRegistro) { this.fechaRegistro = fechaRegistro; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return "Reclamo ID: " + idReclamo + ", Cliente: " + idCliente + ", Tipo: " + tipo + ", Canal: " + canalIngreso + ", Estado: " + (estado != null ? estado : "Pendiente");
    }
}