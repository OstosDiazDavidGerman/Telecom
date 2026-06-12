/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

public class Producto {
    
    // --- 1. ATRIBUTOS DE PERSISTENCIA (POJO) ---
    private int idProducto;
    private String nombre;
    private String descripcion;
    private double precio;
    private int stock;
    private boolean activo;

    // --- 2. CONSTRUCTORES ---
    
    public Producto() {
        // Constructor vacío necesario para el mapeo del ResultSet
    }
    
    // Constructor completo
    public Producto(int idProducto, String nombre, String descripcion, double precio, int stock, boolean activo) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
        this.activo = activo;
    }

    // --- 3. GETTERS Y SETTERS (La parte que faltaba) ---

    // MÉTODOS CLAVE PARA EL REPOSITORIO
    
    public int getIdProducto() {
        // ESTE MÉTODO ERA EL FALTANTE que causaba el error 'cannot find symbol'
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    
    // --- 4. MÉTODO TOSTRING (Para la evidencia) ---

    @Override
    public String toString() {
        return "ID: " + idProducto + ", Nombre: " + nombre + ", Precio: " + precio + ", Stock: " + stock + ", Activo: " + activo;
    }
}