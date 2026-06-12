/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package abstractfactory;

/**
 *
 * @author DAVID
 */
public class GestorFacturacionFactory implements GestorReclamoFactory {
    @Override
    public ResolverReclamo crearResolver() {
        return new ResolverFacturacion();
    }
    @Override
    public RegistroSolucion crearRegistro() {
        return new RegistroFacturacion();
    }
}
