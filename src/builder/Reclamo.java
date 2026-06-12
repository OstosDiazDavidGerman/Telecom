/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package builder;

/**
 *
 * @author DAVID
 */
public class Reclamo {
    // Atributos obligatorios
    private final String idReclamo;
    private final String fechaRegistro;
    private final String tipo;
    private final String descripcion;

    // Atributos opcionales / que se asignan después
    private final String canalIngreso; 
    private final String idCliente;
    private final String estado;
    
    // Constructor privado que recibe el Builder
    private Reclamo(ReclamoBuilder builder) {
        this.idReclamo = builder.idReclamo;
        this.fechaRegistro = builder.fechaRegistro;
        this.tipo = builder.tipo;
        this.descripcion = builder.descripcion;
        this.canalIngreso = builder.canalIngreso;
        this.idCliente = builder.idCliente;
        this.estado = builder.estado;
    }

    // Getters para el producto
    public String getTipo() { return tipo; }
    public String getIdReclamo() { return idReclamo; }
    public String getEstado() { return estado; }
    
    @Override
    public String toString() {
        return "Reclamo [ID=" + idReclamo + ", Cliente=" + idCliente + ", Tipo=" + tipo + ", Estado=" + estado + ", Canal=" + canalIngreso + ", Descripción='" + descripcion + "']";
    }
    public static class ReclamoBuilder {
        // Atributos obligatorios (final)
        private final String idReclamo;
        private final String fechaRegistro;
        private final String tipo;
        private final String descripcion;

        // Atributos opcionales con valores por defecto
        private String canalIngreso = "Call Center"; // Valor por defecto
        private String idCliente = "N/A";
        private String estado = "ABIERTO"; // Estado inicial por defecto 

        // Constructor del Builder: pide los campos obligatorios (ID, Tipo, Descripción)
        public ReclamoBuilder(String idReclamo, String tipo, String descripcion) {
            this.idReclamo = idReclamo;
            this.tipo = tipo;
            this.descripcion = descripcion;
            this.fechaRegistro = new java.util.Date().toString();
        }

        // Métodos de construcción para atributos opcionales/variables
        public ReclamoBuilder conCanalIngreso(String canalIngreso) {
            this.canalIngreso = canalIngreso;
            return this;
        }

        public ReclamoBuilder paraCliente(String idCliente) {
            this.idCliente = idCliente;
            return this;
        }
        
        // Método final para construir el objeto
        public Reclamo build() {
            return new Reclamo(this);
        }
    }
}