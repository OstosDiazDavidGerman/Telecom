/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repositoryy;

import Repository.MySQL.MySQLReclamoRepository;
import entidades.Reclamo;

public class MainEvidenciaRegistroReclamo {
    
    public static void main(String[] args) {
        
        MySQLReclamoRepository reclamoRepo = new MySQLReclamoRepository(); 
        
        System.out.println("=========================================================");
        System.out.println(" EVIDENCIA: REGISTRO DE RECLAMO (LÓGICA DE NEGOCIO)");
        System.out.println("=========================================================");

        try {
            // --- PRERREQUISITOS ASUMIDOS ---
            // 1. OBTENER VALORES VÁLIDOS PARA FKs
            // ID del cliente de la última evidencia exitosa:
            String idClienteValido = "898347b2-1a12-4fc2-9"; 
            
            // Asumimos que existen estos IDs en sus respectivas tablas:
            int idAreaValida = 1;     
            int idUsuarioValido = 1;  

            // 2. CREAR EL OBJETO RECLAMO (6 parámetros de entrada)
            Reclamo nuevoReclamo = new Reclamo(
                idClienteValido,
                idAreaValida,          
                idUsuarioValido,       
                "Fallo de Servicio",   
                "Falla en el servicio de Internet fijo desde hace 48 horas. La señal se pierde intermitentemente.", 
                "Web"                  
            );
            
            System.out.println("--- 1. Intentando Registrar Reclamo ---");
            
            // 3. REGISTRAR LLAMANDO AL REPOSITORY
            int idGenerado = reclamoRepo.registrarReclamo(nuevoReclamo);
            
            // 4. EVIDENCIA DE ÉXITO
            if (idGenerado > 0) {
                System.out.println("\n✅ ÉXITO EN EL REGISTRO DE RECLAMO.");
                System.out.println("   - Reclamo ID Generado: " + idGenerado);
                System.out.println("   - Detalle: " + nuevoReclamo.toString());
                System.out.println("   - Estado Inicial en BD: Pendiente");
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
