/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repositoryy;

import Repository.MySQL.MySQLEncuestaRepository;
import entidades.EncuestaSatisfaccion;

public class MainEvidenciaRegistroEncuesta {
    
    public static void main(String[] args) {
        
        MySQLEncuestaRepository encuestaRepo = new MySQLEncuestaRepository(); 
        
        System.out.println("=========================================================");
        System.out.println(" EVIDENCIA: REGISTRO DE ENCUESTA DE SATISFACCIÓN (RF-09)");
        System.out.println("=========================================================");

        try {
            // 1. USAR EL ID DE CLIENTE VÁLIDO (Usamos el cliente 'Laura Montes' que se usó en el reclamo 1)
            // Sustituye este valor por el ID exacto que tienes en tu base de datos para ese cliente.
            String idClienteEncuesta = "898347b2-1a12-4fc2-9"; // Reemplaza con el ID real de tu cliente de prueba (debe ser un String UUID)
            int puntaje = 5; // Puntaje Máximo
            
            // 2. CREAR EL OBJETO ENCUESTA
            EncuestaSatisfaccion nuevaEncuesta = new EncuestaSatisfaccion(
                idClienteEncuesta,
                puntaje,
                "El servicio fue restaurado muy rápidamente. Excelente atención de la señorita del Área Técnica."
            );
            
            System.out.println("--- 1. Intentando Registrar Encuesta ---");
            
            // 3. REGISTRAR LLAMANDO AL REPOSITORY
            int idGenerado = encuestaRepo.registrarEncuesta(nuevaEncuesta);
            
            // 4. EVIDENCIA DE ÉXITO
            if (idGenerado > 0) {
                System.out.println("\n✅ ÉXITO EN EL REGISTRO DE LA ENCUESTA.");
                System.out.println("   - Encuesta ID Generado: " + idGenerado);
                System.out.println("   - Detalle: " + nuevaEncuesta.toString());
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