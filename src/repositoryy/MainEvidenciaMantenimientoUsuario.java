/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repositoryy;

import Repository.MySQL.MySQLUsuarioRepository;
import entidades.Usuario;
import repositoryy.IUsuarioRepository;

import java.util.List;
import java.util.Optional;

public class MainEvidenciaMantenimientoUsuario {
    
    public static void main(String[] args) {
        
        IUsuarioRepository usuarioRepo = new MySQLUsuarioRepository(); 
        final int idUsuarioPrueba;  
        
        System.out.println("=========================================================");
        System.out.println(" EVIDENCIA: MANTENIMIENTO DE USUARIOS (CRUD)");
        System.out.println("=========================================================");

        try {
            // A. PRUEBA DE INSERTAR (CREATE)
            String nombreUnico = "j.perez_" + System.currentTimeMillis(); // Esto generará un nombre único (ej: j.perez_1700877000000)
            Usuario nuevoUsuario = new Usuario(nombreUnico, "pass123", "TECNICO");
            System.out.println("\n--- 1. Pruebas de INSERCIÓN ---");
            idUsuarioPrueba = usuarioRepo.insertar(nuevoUsuario);
            System.out.println("[INSERTAR]: Usuario ID " + idUsuarioPrueba + " insertado via SP.");
            
            // B. PRUEBA DE CONSULTAR TODOS (READ)
            System.out.println("\n--- 2. Pruebas de CONSULTA (Listar Todos) ---");
            List<Usuario> listaUsuarios = usuarioRepo.consultarTodos();
            System.out.println("LISTA OBTENIDA VIA SP:");
            listaUsuarios.forEach(System.out::println);
            
            // C. PRUEBA DE ACTUALIZAR (UPDATE)
            Usuario usuarioActualizar = new Usuario(
             idUsuarioPrueba, 
                "j.perez_update", 
                "new_pass_456", 
                "ADMIN",         // <-- Este era el 4to parámetro
                true             // <-- AÑADE EL 5to PARÁMETRO: activo = true
            );
            System.out.println("\n--- 3. Pruebas de ACTUALIZACIÓN (ID: " + idUsuarioPrueba + ") ---");
            usuarioRepo.actualizar(usuarioActualizar);
            System.out.println("[ACTUALIZAR]: Usuario ID " + idUsuarioPrueba + " actualizado a ADMIN.");
            
            // D. VERIFICACIÓN DE LA ACTUALIZACIÓN
            System.out.println("\n--- 4. Verificación Post-Actualización ---");
            listaUsuarios = usuarioRepo.consultarTodos();
            Optional<Usuario> usuarioVerificado = listaUsuarios.stream()
                .filter(u -> u.getIdUsuario() == idUsuarioPrueba)
                .findFirst();
                
            usuarioVerificado.ifPresent(u -> System.out.println("[VERIFICACIÓN]: Estado Final: " + u));
            
            // E. PRUEBA DE ELIMINAR (DELETE)
            System.out.println("\n--- 5. Pruebas de ELIMINACIÓN (ID: " + idUsuarioPrueba + ") ---");
            usuarioRepo.eliminar(idUsuarioPrueba);
            System.out.println("[ELIMINAR]: Usuario ID " + idUsuarioPrueba + " eliminado via SP.");

            // F. VERIFICACIÓN DE LA ELIMINACIÓN
            System.out.println("\n--- 6. Verificación Post-Eliminación ---");
            listaUsuarios = usuarioRepo.consultarTodos();
            boolean eliminado = listaUsuarios.stream().noneMatch(u -> u.getIdUsuario() == idUsuarioPrueba);
            
            if (eliminado) {
                 System.out.println("✅ VERIFICACIÓN ÉXITO: El Usuario ID " + idUsuarioPrueba + " ya no existe en la lista.");
            } else {
                 System.err.println("❌ ERROR: El Usuario ID " + idUsuarioPrueba + " sigue apareciendo.");
            }
            
            
        } catch (Exception e) {
            System.err.println("\n[ERROR CRÍTICO]: Fallo en la ejecución del Mantenimiento de Usuario.");
            e.printStackTrace();
        }
        System.out.println("=========================================================");
    }
}
