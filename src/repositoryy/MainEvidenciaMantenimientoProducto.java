/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repositoryy;

import Repository.MySQL.MySQLProductoRepository;
import entidades.Producto;
import repositoryy.IProductoRepository;

import java.util.List;

public class MainEvidenciaMantenimientoProducto {
    
    public static void main(String[] args) {
        
        // Inicialización (Inyección de dependencia en sí mismo para la prueba)
        IProductoRepository repository = new MySQLProductoRepository(); 
        int idProductoPrueba = 0; // Inicializamos a 0.

        System.out.println("=========================================================");
        System.out.println("  EVIDENCIA: Mantenimiento de Productos (CRUD con SPs) ");
        System.out.println("=========================================================");

        try {
            // -----------------------------------------------------------------
            // A. EVIDENCIA INSERTAR (SP_PRODUCTO_INSERTAR)
            // -----------------------------------------------------------------
            System.out.println("\n--- 1. Pruebas de INSERCIÓN ---");
            Producto p1 = new Producto(0, "Servicio Fijo Básico", "Internet 100Mbps + Teléfono", 79.90, 50, true);
            repository.insertar(p1);
            
            Producto p2 = new Producto(0, "Servicio Móvil Premium", "Datos ilimitados + Roaming", 99.50, 100, true);
            repository.insertar(p2);
            
            // -----------------------------------------------------------------
            // B. EVIDENCIA CONSULTAR (SP_PRODUCTO_CONSULTAR)
            // -----------------------------------------------------------------
            System.out.println("\n--- 2. Pruebas de CONSULTA (Listar Todos) ---");
            List<Producto> listaProductos = repository.consultarTodos();
            System.out.println("   [LISTA OBTENIDA VÍA SP]:");
            listaProductos.forEach(p -> System.out.println("   " + p));
            
            // Obtenemos el ID del primer producto para la actualización
            if (!listaProductos.isEmpty()) {
                // Aquí asignamos el ID del primer producto a la variable local
                idProductoPrueba = listaProductos.get(0).getIdProducto(); 
                System.out.println("   [DEBUG]: ID de producto para pruebas: " + idProductoPrueba);
            } else {
                 System.out.println("No hay productos para probar Actualizar/Eliminar.");
                 return; 
            }

            // -----------------------------------------------------------------
            // C. EVIDENCIA ACTUALIZAR (SP_PRODUCTO_ACTUALIZAR)
            // -----------------------------------------------------------------
            System.out.println("\n--- 3. Pruebas de ACTUALIZACIÓN ---");
            Producto productoAActualizar = new Producto(idProductoPrueba, "Servicio Fijo Básico (MEJORADO)", 
                                                        "Internet 200Mbps + Teléfono HD", 89.90, 55, true);
            repository.actualizar(productoAActualizar);
            
            // --- CORRECCIÓN ---
            // Capturamos el valor en una variable final para usarla en la lambda.
            final int idBusquedaActualizacion = idProductoPrueba; 
            
            // Volvemos a consultar para verificar el cambio
            System.out.println("   [VERIFICACIÓN] Listando productos tras Actualizar:");
            repository.consultarTodos().stream()
                      .filter(p -> p.getIdProducto() == idBusquedaActualizacion) 
                      .forEach(p -> System.out.println("   Estado Final: " + p));

            // -----------------------------------------------------------------
            // D. EVIDENCIA ELIMINAR (SP_PRODUCTO_ELIMINAR - Baja Lógica)
            // -----------------------------------------------------------------
            System.out.println("\n--- 4. Pruebas de ELIMINACIÓN ---");
            repository.eliminar(idProductoPrueba);
            
            // --- CORRECCIÓN ---
            // Reutilizamos la variable final para la verificación de eliminación
            final int idBusquedaEliminacion = idProductoPrueba;
            
            // Volvemos a consultar para verificar que ya no aparece
            System.out.println("   [VERIFICACIÓN] Listando todos. El producto ID " + idBusquedaEliminacion + " NO debe aparecer:");
            repository.consultarTodos().stream()
                .filter(p -> p.getIdProducto() == idBusquedaEliminacion)
                .forEach(p -> System.out.println("   ERROR: Producto eliminado sigue visible: " + p)); // No debería imprimir nada

        } catch (Exception e) {
            System.err.println("\n[ERROR CRÍTICO]: Fallo en la ejecución del mantenimiento.");
            e.printStackTrace();
        }
        System.out.println("=========================================================");
    }
}