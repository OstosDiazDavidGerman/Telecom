/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Composite;

/**
 *
 * @author DAVID
 */
public class DemoComposite {
    public static void main(String[] args) {

        System.out.println("--- Estructura Organizacional de TeleCom+ (Composite) ---");
        
        // --- 1. Crear Hojas (Usuarios) ---
        Usuario agente1 = new Usuario("U101", "María López", "Agente Call Center");
        Usuario agente2 = new Usuario("U102", "Pedro Soto", "Agente Call Center");
        Usuario tecnico1 = new Usuario("T201", "Ana Gómez", "Técnico Especialista");
        Usuario tecnico2 = new Usuario("T202", "Luis Pérez", "Técnico Básico");
        
        // --- 2. Crear Compuestos (Áreas) ---
        Area areaFacturacion = new Area("A01", "Facturación y Cobranza");
        Area areaSoporteBasico = new Area("A02", "Soporte Técnico Básico");
        Area areaSoporteEspecializado = new Area("A03", "Soporte Técnico Avanzado");
        
        // --- 3. Construir la Jerarquía ---
        
        // Área de Facturación solo tiene Agentes
        areaFacturacion.agregar(agente1);
        areaFacturacion.agregar(agente2);
        
        // Área de Soporte tiene dos subáreas (anidamiento de compuestos)
        Area areaTecnica = new Area("A04", "Dirección Técnica");
        areaTecnica.agregar(areaSoporteBasico); // Agrega un compuesto
        areaTecnica.agregar(areaSoporteEspecializado); // Agrega un compuesto
        
        // Agregar usuarios a las subáreas
        areaSoporteBasico.agregar(tecnico2);
        areaSoporteEspecializado.agregar(tecnico1);

        // --- 4. Crear el Componente Raíz ---
        Area oficinaPrincipal = new Area("R00", "TeleCom+ Global");
        oficinaPrincipal.agregar(areaFacturacion);
        oficinaPrincipal.agregar(areaTecnica);
        
        // --- 5. Operación Uniforme ---
        // Al llamar a la raíz, se muestra toda la estructura de forma recursiva.
        System.out.println("\nEstructura Global:");
        oficinaPrincipal.mostrarEstructura();
    }
}