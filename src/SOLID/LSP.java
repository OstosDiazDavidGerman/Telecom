/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SOLID;

abstract class Notificacion {
    public abstract void enviar(String destino, String mensaje);
}

class NotificacionEmail extends Notificacion {
    @Override
    public void enviar(String destino, String mensaje) {
        System.out.println("📧 Email a " + destino + ": " + mensaje);
    }
}

class NotificacionSMS extends Notificacion {
    @Override
    public void enviar(String destino, String mensaje) {
        System.out.println("📱 SMS a " + destino + ": " + mensaje);
    }
}

public class LSP {
    static void avisarCliente(Notificacion noti, String destino, String mensaje) {
        noti.enviar(destino, mensaje);
    }

    public static void main(String[] args) {
        Notificacion email = new NotificacionEmail();
        Notificacion sms = new NotificacionSMS();

        avisarCliente(email, "cliente@telecom.com", "Su reclamo fue recibido.");
        avisarCliente(sms, "999888777", "Su reclamo fue recibido.");
    }
}
