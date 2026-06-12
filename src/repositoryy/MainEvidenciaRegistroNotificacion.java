/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repositoryy;

import Repository.MySQL.MySQLNotificacionRepository;
import entidades.Notificacion;

public class MainEvidenciaRegistroNotificacion {
    
    public static void main(String[] args) {
        
        MySQLNotificacionRepository notificacionRepo = new MySQLNotificacionRepository(); 
        
        System.out.println("=========================================================");
        System.out.println(" EVIDENCIA: REGISTRO DE NOTIFICACIONES (RF-07)");
        System.out.println("=========================================================");

        try {
            // 1. USAR EL ID DE RECLAMO VÁLIDO (El reclamo ID 1 que ya resolviste)
            int idReclamoNotificar = 1; 
            
            // 2. CREAR EL OBJETO NOTIFICACIÓN (Simulamos la notificación de 'Resuelto')
            Notificacion nuevaNotificacion = new Notificacion(
                idReclamoNotificar,
                "SMS",
                "Estimado cliente, su reclamo ID " + idReclamoNotificar + " ha sido RESUELTO. Su servicio ha sido restaurado. Gracias por su paciencia."
            );
            
            System.out.println("--- 1. Intentando Registrar Notificación ---");
            
            // 3. REGISTRAR LLAMANDO AL REPOSITORY
            int idGenerado = notificacionRepo.registrarNotificacion(nuevaNotificacion);
            
            // 4. EVIDENCIA DE ÉXITO
            if (idGenerado > 0) {
                System.out.println("\n✅ ÉXITO EN EL REGISTRO DE LA NOTIFICACIÓN.");
                System.out.println("   - Notificación ID Generado: " + idGenerado);
                System.out.println("   - Detalle: " + nuevaNotificacion.toString());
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
