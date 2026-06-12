/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package NotiAdapter;

public class ServicioSMS {
    public void conectarGateway() {
        System.out.println("SMS Service: Conectado a la API del proveedor de SMS.");
    }

    public void despacharMensaje(String numeroTelefono, String textoSMS) {
        System.out.println("SMS Service: Enviando SMS a " + numeroTelefono + ". Contenido: '" + textoSMS.substring(0, Math.min(textoSMS.length(), 30)) + "...'");
    }
}