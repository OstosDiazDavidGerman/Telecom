/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package NotiAdapter;

/**
 *
 * @author DAVID
 */
public abstract class EmailAdapter implements Notificador {
    private final String emailCliente;
    private final ServicioEmail servicioEmail;

    public EmailAdapter(String emailCliente) {
        this.emailCliente = emailCliente;
        this.servicioEmail = new ServicioEmail();
    }

    @Override
    public void enviarNotificacion(String idReclamo, String mensaje) {
        servicioEmail.autenticar("API_TOKEN_123");
        String asunto = "Actualizacion de Reclamo #" + idReclamo;
       
        servicioEmail.sendMail(emailCliente, asunto, mensaje);
    }
}
