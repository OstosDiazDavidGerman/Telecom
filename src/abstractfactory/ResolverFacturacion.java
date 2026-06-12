/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package abstractfactory;

/**
 *
 * @author DAVID
 */
public class ResolverFacturacion implements ResolverReclamo {
    @Override
    public void resolver(String idReclamo) {
        System.out.println("[Facturación] 💰 Revisando y ajustando el saldo para el reclamo " + idReclamo + ".");
    }
}

