/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repositoryy;

import Repository.MySQL.MySQLResolucionRepository;
import entidades.Resolucion;

/**
 *
 * @author DAVID
 */
public class MainEvidenciaRegistroResolucion {
    
    public static void main(String[] args) {
        
        MySQLResolucionRepository resolucionRepo = new MySQLResolucionRepository(); 
        
        System.out.println("=========================================================");
        System.out.println(" EVIDENCIA: REGISTRO DE RESOLUCIÓN (LÓGICA DE NEGOCIO)");
        System.out.println("=========================================================");

        try {
            // 1. USAR UN ID DE RECLAMO VÁLIDO (El que generaste en la evidencia anterior)
            int idReclamoAResolver = 1; 
            
            // 2. CREAR EL OBJETO RESOLUCIÓN
            Resolucion nuevaResolucion = new Resolucion(
                idReclamoAResolver,
                "Se reinició el router del cliente de forma remota y se confirmó la estabilidad del servicio. Se aplicó un descuento por el inconveniente."
            );
            
            System.out.println("--- 1. Intentando Registrar Resolución y Actualizar Reclamo ---");
            
            // 3. REGISTRAR LLAMANDO AL REPOSITORY
            int idGenerado = resolucionRepo.registrarResolucion(nuevaResolucion);
            
            // 4. EVIDENCIA DE ÉXITO
            if (idGenerado > 0) {
                System.out.println("\n✅ ÉXITO EN EL REGISTRO DE RESOLUCIÓN.");
                System.out.println("   - Resolución ID Generado: " + idGenerado);
                System.out.println("   - Detalle: " + nuevaResolucion.toString());
                System.out.println("   - **VERIFICACIÓN:** Revisar la tabla RECLAMO. El ID " + idReclamoAResolver + " debe estar en estado 'Resuelto'.");
            } else {
                System.err.println("\n❌ FALLO EN EL REGISTRO. ID generado inválido (-1).");
            }
            
        } catch (Exception e) {
            System.err.println("\n[ERROR CRÍTICO]: Fallo en la ejecución de la Lógica de Negocio.");
            e.printStackTrace();
        }
        System.out.println("=========================================================");
    }
}
