/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package singleton;

/**
 *
 * @author DAVID
 */
public class SistemaDeGestionReclamos {

    // 1. Instancia estática y privada de la misma clase.
    private static SistemaDeGestionReclamos instanciaUnica;

    // Atributos de ejemplo que sólo deben existir una vez
    private String nombreEmpresa = "TeleCom+";
    private String version = "1.0.0";

    // 2. Constructor privado para evitar instanciación externa.
    private SistemaDeGestionReclamos() {
        // Inicialización de recursos o configuración global aquí
        System.out.println("Sistema de Gestión de Reclamos de TeleCom+ iniciado.");
    }

    // 3. Método estático para obtener la única instancia (Lazy Initialization).
    public static SistemaDeGestionReclamos getInstancia() {
        if (instanciaUnica == null) {
            // Sincronización para entornos multihilo (opcional pero recomendado)
            synchronized (SistemaDeGestionReclamos.class) {
                if (instanciaUnica == null) {
                    instanciaUnica = new SistemaDeGestionReclamos();
                }
            }
        }
        return instanciaUnica;
    }

    // Método de negocio (ejemplo)
    public void registrarLog(String mensaje) {
        System.out.println("[CRM Log] " + mensaje);
    }
}