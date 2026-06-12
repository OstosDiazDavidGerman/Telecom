/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package abstractfactory;

/**
 *
 * @author DAVID
 */
public interface GestorReclamoFactory {
    // Método para crear el componente de resolución
    ResolverReclamo crearResolver();
    
    // Método para crear el componente de registro
    RegistroSolucion crearRegistro();
}
