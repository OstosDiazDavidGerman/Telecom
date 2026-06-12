/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ReclamoFacade;

import NotiAdapter.Notificador;

/**
 *
 * @author DAVID
 */
public class FacadeCierreReclamo {
     private SubsistemaReclamo reclamoSys;
    private SubsistemaResolucion resolucionSys;
    private SubsistemaEncuesta encuestaSys;
    private SubsistemaNotificacion notificacionSys;

    // El Facade recibe el Notificador (el Adapter) como dependencia.
    public FacadeCierreReclamo(Notificador notificador) {
        this.reclamoSys = new SubsistemaReclamo();
        this.resolucionSys = new SubsistemaResolucion();
        this.encuestaSys = new SubsistemaEncuesta();
        this.notificacionSys = new SubsistemaNotificacion(notificador);
    }

    public boolean procesarCierreExitoso(String idReclamo, String idCliente, String detallesResolucion, String responsable) {
        System.out.println("\n--- INICIANDO PROCESO DE CIERRE DE RECLAMO ---");

        // 1. Registrar la solución (RF-08)
        resolucionSys.registrarSolucion(idReclamo, detallesResolucion, responsable);

        // 2. Actualizar el estado del reclamo (Resolución)
        reclamoSys.actualizarEstado(idReclamo, "Resuelto");

        // 3. Enviar notificación al cliente (Usando el Adapter internamente)
        String mensajeCierre = "Su reclamo ha sido resuelto. Por favor, confirme la solucion en el sistema.";
        notificacionSys.notificarCierre(idReclamo, mensajeCierre);

        // 4. Enviar encuesta de satisfacción (RF-09)
        encuestaSys.enviarEnlace(idCliente);

        // 5. Cierre definitivo
        reclamoSys.actualizarEstado(idReclamo, "Cerrado");

        System.out.println("--- PROCESO DE CIERRE FINALIZADO ---");
        return true;
    }
}
