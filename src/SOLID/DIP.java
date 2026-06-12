/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SOLID;

interface Notificador {
    void enviar(String destino, String mensaje);
}

class NotificadorEmail implements Notificador {
    @Override
    public void enviar(String destino, String mensaje) {
        System.out.println("📧 Email enviado a " + destino + ": " + mensaje);
    }
}

class NotificadorSMS implements Notificador {
    @Override
    public void enviar(String destino, String mensaje) {
        System.out.println("📱 SMS enviado a " + destino + ": " + mensaje);
    }
}

class ReclamoService {
    private final Notificador notificador;

    public ReclamoService(Notificador notificador) {
        this.notificador = notificador;
    }

    public void cerrarReclamo(String idReclamo, String destino) {
        System.out.println("✅ Reclamo " + idReclamo + " cerrado correctamente.");
        notificador.enviar(destino, "Su reclamo " + idReclamo + " ha sido cerrado.");
    }
}

public class DIP {
    public static void main(String[] args) {
        ReclamoService servicioEmail = new ReclamoService(new NotificadorEmail());
        servicioEmail.cerrarReclamo("R005", "cliente@telecom.com");

        ReclamoService servicioSMS = new ReclamoService(new NotificadorSMS());
        servicioSMS.cerrarReclamo("R006", "999555333");
    }
}
