/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package State;

/**
 *
 * @author DAVID
 */
public class EstadoCerrado implements EstadoReclamo {
    @Override
    public void asignar(Reclamo reclamo) {
        System.err.println("[CERRADO]: Caso finalizado. Cree un nuevo reclamo si el problema persiste.");
    }
    @Override
    public void resolver(Reclamo reclamo) {
        System.err.println("[CERRADO]: Caso archivado, no se permiten modificaciones.");
    }
    @Override
    public void cerrar(Reclamo reclamo) {
        System.err.println("[CERRADO]: El caso ya se encuentra cerrado.");
    }
    @Override
    public String getNombreEstado() {
        return "CERRADO";
    }
}