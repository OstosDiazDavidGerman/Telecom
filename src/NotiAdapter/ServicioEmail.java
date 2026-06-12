/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package NotiAdapter;

/**
 *
 * @author DAVID
 */
public class ServicioEmail {
    public void autenticar(String token) {
        System.out.println("Email Service: Autenticacion exitosa con token: " + token);
    }

    // El método del Adaptee tiene una firma específica
    public void sendMail(String toEmail, String subject, String body) {
        System.out.println("Email Service: Enviando email a " + toEmail + ". Asunto: " + subject);
    }
}
