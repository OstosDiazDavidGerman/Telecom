/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package abstractfactory;

/**
 *
 * @author DAVID
 */
public class GestorTecnicoFactory implements GestorReclamoFactory {
    @Override
    public ResolverReclamo crearResolver() {
        return new ResolverTecnico();
    }
    @Override
    public RegistroSolucion crearRegistro() {
        return new RegistroTecnico();
    }
}
