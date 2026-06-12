/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Command;

import java.util.ArrayList;
import java.util.List;

// Invoker (Invocador): Almacena y ejecuta los comandos
public class AgenteCallCenter {
    private List<IComandoReclamo> colaComandos = new ArrayList<>();

    // Método para guardar un comando en la cola
    public void recibirComando(IComandoReclamo comando) {
        colaComandos.add(comando);
        System.out.println("   [INVOKER]: Comando recibido y puesto en la cola de tareas.");
    }

    // Método para ejecutar todos los comandos de la cola
    public void procesarCola() {
        System.out.println("\n--- Agente procesando cola de tareas ---");
        for (IComandoReclamo comando : colaComandos) {
            comando.ejecutar();
        }
        colaComandos.clear();
        System.out.println("--- Cola de tareas vaciada ---");
    }
}