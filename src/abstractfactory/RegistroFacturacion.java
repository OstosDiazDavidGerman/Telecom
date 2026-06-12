/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package abstractfactory;

/**
 *
 * @author DAVID
 */
public class RegistroFacturacion implements RegistroSolucion {
    @Override
    public void registrar(String idReclamo, String detalle) {
        System.out.println("[Facturación] 📝 Registrada resolución en la DB: " + detalle);
    }
}
