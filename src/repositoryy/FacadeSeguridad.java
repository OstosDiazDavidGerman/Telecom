/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repositoryy;


import repositoryy.IUsuarioRepository;
import entidades.Usuario;

// FacadeSeguridad: Simplifica el acceso a las funciones de autenticación.
public class FacadeSeguridad {
    
    // Inyectamos la dependencia (DIP). Solo conocemos la interfaz, no la implementación MySQL.
    private final IUsuarioRepository usuarioRepository; 

    public FacadeSeguridad(IUsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Valida las credenciales y devuelve el usuario si es válido.
     * @return El objeto Usuario si la autenticación es exitosa; null en caso contrario.
     */
    public Usuario iniciarSesion(String nombreUsuario, String contraseña) {
        System.out.println("\n[FACADE SEGURIDAD]: Intentando iniciar sesión para: " + nombreUsuario);
        
        // La llamada al repositorio es simple y limpia
        Usuario usuario = usuarioRepository.validarCredenciales(nombreUsuario, contraseña);
        
        if (usuario != null) {
            System.out.println("   [RESULTADO]: ✅ Autenticación Exitosa.");
        } else {
            System.out.println("   [RESULTADO]: ❌ Credenciales Inválidas.");
        }
        return usuario;
    }
}