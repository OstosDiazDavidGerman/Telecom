/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

import java.util.Date;

// Clase para contener los datos consolidados del reporte (Reporte Detalle)
public class ReclamoReporteDTO {
    // Reclamo
    private int idReclamo;
    private Date fechaRegistro;
    private String tipoReclamo;
    private String descripcionReclamo;
    private String estado;
    private String canalIngreso;
    
    // Cliente
    private String nombreCliente;
    private String apellidoCliente;
    private String DNI;
    
    // Área
    private String nombreArea;
    
    // Resolución
    private Date fechaResolucion;
    private String descripcionResolucion;

    // --- Constructor, Getters y Setters ---

    // Este DTO no necesita constructor para Inserción, solo para Mapeo (Setters)

    public int getIdReclamo() { return idReclamo; }
    public void setIdReclamo(int idReclamo) { this.idReclamo = idReclamo; }
    // ... (Añadir el resto de getters/setters para los campos de arriba)
    public Date getFechaRegistro() { return fechaRegistro; }
public void setFechaRegistro(Date fechaRegistro) { this.fechaRegistro = fechaRegistro; }

public String getTipoReclamo() { return tipoReclamo; }
public void setTipoReclamo(String tipoReclamo) { this.tipoReclamo = tipoReclamo; }

public String getDescripcionReclamo() { return descripcionReclamo; }
public void setDescripcionReclamo(String descripcionReclamo) { this.descripcionReclamo = descripcionReclamo; }

public String getEstado() { return estado; }
public void setEstado(String estado) { this.estado = estado; }

public String getCanalIngreso() { return canalIngreso; }
public void setCanalIngreso(String canalIngreso) { this.canalIngreso = canalIngreso; }

// Cliente
public String getNombreCliente() { return nombreCliente; }
public void setNombreCliente(String nombreCliente) { this.nombreCliente = nombreCliente; }

public String getApellidoCliente() { return apellidoCliente; }
public void setApellidoCliente(String apellidoCliente) { this.apellidoCliente = apellidoCliente; }

public String getDNI() { return DNI; }
public void setDNI(String DNI) { this.DNI = DNI; }

// Área
public String getNombreArea() { return nombreArea; }
public void setNombreArea(String nombreArea) { this.nombreArea = nombreArea; }

// Resolución
public Date getFechaResolucion() { return fechaResolucion; }
public void setFechaResolucion(Date fechaResolucion) { this.fechaResolucion = fechaResolucion; }

public String getDescripcionResolucion() { return descripcionResolucion; }
public void setDescripcionResolucion(String descripcionResolucion) { this.descripcionResolucion = descripcionResolucion; }
    
    @Override
    public String toString() {
        String res = descripcionResolucion != null ? "SÍ" : "NO";
        return String.format(
            "| ID: %d | Fecha Reg: %s | Cliente: %s %s (DNI: %s)\n" +
            "| Tipo: %s | Área Resp: %s | Estado: %s\n" +
            "| Desc. Reclamo: %s\n" +
            "| Resuelto: %s | Desc. Res: %s",
            idReclamo, 
            fechaRegistro,
            nombreCliente,
            apellidoCliente,
            DNI,
            tipoReclamo,
            nombreArea,
            estado,
            descripcionReclamo.substring(0, Math.min(descripcionReclamo.length(), 60)) + "...",
            res,
            descripcionResolucion != null ? descripcionResolucion.substring(0, Math.min(descripcionResolucion.length(), 60)) + "..." : "N/A"
        );
    }
}
