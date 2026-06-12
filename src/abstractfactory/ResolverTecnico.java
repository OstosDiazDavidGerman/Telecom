/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package abstractfactory;

/**
 *
 * @author DAVID
 */
public class ResolverTecnico implements ResolverReclamo {
    @Override
    public void resolver(String idReclamo) {
        System.out.println("[Técnica] 📡 Enviando reset de señal o programando visita técnica para el reclamo " + idReclamo + ".");
    }
}
