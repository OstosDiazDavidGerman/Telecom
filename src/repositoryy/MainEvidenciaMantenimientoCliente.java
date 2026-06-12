/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repositoryy;

import Repository.MySQL.MySQLClienteRepository;
import entidades.Cliente;
import repositoryy.IClienteRepository;

import java.util.List;

public class MainEvidenciaMantenimientoCliente {
    
    public static void main(String[] args) {
        
        IClienteRepository repository = new MySQLClienteRepository(); 
        String idClientePrueba = null; 
        
        System.out.println("=========================================================");
        System.out.println(" EVIDENCIA: Mantenimiento de Clientes (CRUD con SPs) ");
        System.out.println("  (Modelo: Nombres, Apellidos, Email | Eliminación Física)");
        System.out.println("=========================================================");

        try {
            // ... (Pruebas de Inserción, mismas que antes)
            Cliente c1 = new Cliente("Laura", "Montes", "laura.montes@mail.com");
            repository.insertar(c1); 
            
            Cliente c2 = new Cliente("Ricardo", "Pérez", "ricardo.perez@mail.com");
            repository.insertar(c2); 

            // Tomamos el ID del primer cliente (que ahora es String)
            idClientePrueba = c1.getIdCliente();
            if (idClientePrueba == null || idClientePrueba.isEmpty()) {
                 System.out.println("   [ADVERTENCIA]: El ID no fue asignado correctamente.");
            } else {
                 System.out.println("   [DEBUG]: ID de cliente para pruebas: " + idClientePrueba);
            }
            

            // -----------------------------------------------------------------
            // B. EVIDENCIA CONSULTAR (SP_CLIENTE_CONSULTAR)
            // -----------------------------------------------------------------
            System.out.println("\n--- 2. Pruebas de CONSULTA (Listar Todos) ---");
            List<Cliente> listaClientes = repository.consultarTodos();
            System.out.println("   [LISTA OBTENIDA VÍA SP]:");
            listaClientes.forEach(c -> System.out.println("   " + c));
            
            if (listaClientes.isEmpty()) {
                 System.out.println("No hay clientes para probar Actualizar/Eliminar.");
                 return; 
            }

            // -----------------------------------------------------------------
            // C. EVIDENCIA ACTUALIZAR (SP_CLIENTE_ACTUALIZAR)
            // -----------------------------------------------------------------
            System.out.println("\n--- 3. Pruebas de ACTUALIZACIÓN (4 parámetros) ---");
            Cliente clienteAActualizar = new Cliente(idClientePrueba, "Laura", "Montes (VIP)", "laura.vip.update@mail.com");
            clienteAActualizar.setIdCliente(idClientePrueba);
            clienteAActualizar.setNombres("Laura"); 
            clienteAActualizar.setApellidos("Montes (VIP)"); // Cambio en el apellido
            clienteAActualizar.setEmail("laura.vip.update@mail.com");
            repository.actualizar(clienteAActualizar);
            
           final String idBusquedaEliminacion = idClientePrueba; 
            
            // ... (Verificación de eliminación, la lambda ya funciona con String)

            boolean clienteEliminadoPresente = repository.consultarTodos().stream()
                .anyMatch(c -> c.getIdCliente().equals(idBusquedaEliminacion)); // Usar .equals() para comparar Strings

            if (!clienteEliminadoPresente) {
                 System.out.println("   ✅ Verificación OK. El cliente fue eliminado FÍSICAMENTE de la base de datos.");
            } else {
                System.out.println("   ❌ ERROR. El cliente ID " + idBusquedaEliminacion + " sigue apareciendo en la lista.");
            }

        } catch (Exception e) {
            System.err.println("\n[ERROR CRÍTICO]: Fallo en la ejecución del mantenimiento.");
            e.printStackTrace();
        }
        System.out.println("=========================================================");
    }
}
