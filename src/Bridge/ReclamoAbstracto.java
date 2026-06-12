/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bridge;

/**
 *
 * @author DAVID
 */
public abstract class ReclamoAbstracto {
    protected ICanalIngreso canal; // Referencia al Implementor

    public ReclamoAbstracto(ICanalIngreso canal) {
        this.canal = canal;
    }

    // Método principal de la Abstracción
    public abstract void procesarIngreso(String idReclamo, String descripcion);
}
