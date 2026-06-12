/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prototype;

/**
 *
 * @author DAVID
 */
public class DemoPrototype {
    public static void main(String[] args) {
        String idCaso = "R0045";
        
        // 1. Crear el PROTOTIPO BASE (Notificación por SMS para el caso R0045)
        Notificacion smsBase = new Notificacion(idCaso, "SMS");

        // 2. Clonar el prototipo para la Notificación de CAMBIO DE ESTADO
        Notificacion notiEnProceso = smsBase.clone();
        notiEnProceso.setDestino("998877665");
        notiEnProceso.setContenido("Su reclamo ha cambiado a EN PROCESO.");
        
        // 3. Clonar el prototipo para la Notificación de CIERRE
        Notificacion notiResuelto = smsBase.clone();
        notiResuelto.setDestino("998877665");
        notiResuelto.setContenido("¡Su reclamo ha sido RESUELTO! Por favor, confirme.");
        
        System.out.println(notiEnProceso);
        System.out.println(notiResuelto);
    }
}
