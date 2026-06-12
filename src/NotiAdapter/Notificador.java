
package NotiAdapter;


public interface Notificador {
    void enviarNotificacion(String idReclamo, String mensaje);

    public void enviar(String mensaje_desde_Factory);
}
