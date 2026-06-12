/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package NotiAdapter;


public abstract class SMSAdapter implements Notificador {
    private final String telefonoCliente;
    private final ServicioSMS servicioSMS;

    public SMSAdapter(String telefonoCliente) {
        this.telefonoCliente = telefonoCliente;
        this.servicioSMS = new ServicioSMS();
    }

    @Override
    public void enviarNotificacion(String idReclamo, String mensaje) {
        servicioSMS.conectarGateway();
        String texto = "Reclamo " + idReclamo + ": " + mensaje;
        servicioSMS.despacharMensaje(telefonoCliente, texto);
    }
}
