/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SOLID;

class ReclamoISP {
    private final String id;
    private final String descripcion;

    public ReclamoISP(String id, String descripcion) {
        this.id = id;
        this.descripcion = descripcion;
    }

    public String getId() { return id; }
    public String getDescripcion() { return descripcion; }
}

interface Registro {
    void registrar(ReclamoISP r);
}

interface Consulta {
    ReclamoISP buscar(String id);
}

interface NotificacionCliente {
    void notificar(String clienteId, String mensaje);
}

class GestorRegistro implements Registro {
    @Override
    public void registrar(ReclamoISP r) {
        System.out.println(" Reclamo " + r.getId() + " registrado correctamente.");
    }
}

class GestorConsulta implements Consulta {
    @Override
    public ReclamoISP buscar(String id) {
        System.out.println("🔍 Buscando reclamo " + id + "...");
        return new ReclamoISP(id, "Problema con la señal");
    }
}

class GestorNotificacion implements NotificacionCliente {
    @Override
    public void notificar(String clienteId, String mensaje) {
        System.out.println("📩 Notificando al cliente " + clienteId + ": " + mensaje);
    }
}

public class ISP {
    public static void main(String[] args) {
        Registro reg = new GestorRegistro();
        Consulta cons = new GestorConsulta();
        NotificacionCliente noti = new GestorNotificacion();

        ReclamoISP r = new ReclamoISP("R004", "Interrupción de servicio");
        reg.registrar(r);

        ReclamoISP buscado = cons.buscar("R004");
        noti.notificar("C002", "Su reclamo " + buscado.getId() + " está en proceso.");
    }
}
