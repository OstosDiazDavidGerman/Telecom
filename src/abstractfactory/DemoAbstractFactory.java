/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package abstractfactory;

/**
 *
 * @author DAVID
 */
public class DemoAbstractFactory {

    // Método que utiliza la fábrica abstracta para resolver un reclamo
    public static void gestionarReclamo(GestorReclamoFactory factory, String idReclamo, String resolucionAplicada) {
        
        // 1. Crear la familia de productos (Resolver y Registro)
        ResolverReclamo resolver = factory.crearResolver();
        RegistroSolucion registro = factory.crearRegistro();

        System.out.println("--- Gestionando Reclamo " + idReclamo + " ---");
        
        // 2. Usar los productos (Resolver)
        resolver.resolver(idReclamo); 
        
        // 3. Usar los productos (Registrar)
        registro.registrar(idReclamo, resolucionAplicada);
        System.out.println("--- Gestión Completada ---\n");
    }

    public static void main(String[] args) {
        
        // Reclamo 1: Es de Facturación
        GestorReclamoFactory factoryFacturacion = new GestorFacturacionFactory();
        gestionarReclamo(factoryFacturacion, "R0020_F", "Se aplicó un descuento por cobro indebido.");

        // Reclamo 2: Es Técnico
        GestorReclamoFactory factoryTecnico = new GestorTecnicoFactory();
        gestionarReclamo(factoryTecnico, "R0021_T", "Se reseteó el equipo y se restauró el servicio.");
        
        // El cliente de la fábrica (el main) puede cambiar toda la familia de componentes 
        // simplemente instanciando una fábrica diferente.
    }
}