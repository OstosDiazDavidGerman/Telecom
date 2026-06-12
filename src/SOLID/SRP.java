package SOLID;


class Cliente {
    private final String id;
    private final String email;

    public Cliente(String id, String email) {
        this.id = id;
        this.email = email;
    }

    public String getId() { return id; }
    public String getEmail() { return email; }
}

class Reclamo {
    private final String id;
    private final String descripcion;

    public Reclamo(String id, String descripcion) {
        this.id = id;
        this.descripcion = descripcion;
    }

    public String getId() { return id; }
    public String getDescripcion() { return descripcion; }
}

// Solo registra reclamos
class RegistroReclamo {
    public void registrar(Reclamo r, Cliente c) {
        System.out.println("✅ Reclamo " + r.getId() + " registrado para cliente " + c.getId());
    }
}

// Solo notifica al cliente
class NotificadorCliente {
    public void notificarPorEmail(Cliente c, String mensaje) {
        System.out.println("📧 Enviando email a " + c.getEmail() + ": " + mensaje);
    }
}

public class SRP {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("C001", "cliente@telecom.com");
        Reclamo reclamo = new Reclamo("R001", "Sin señal en zona sur");

        RegistroReclamo registro = new RegistroReclamo();
        NotificadorCliente notificador = new NotificadorCliente();

        registro.registrar(reclamo, cliente);
        notificador.notificarPorEmail(cliente, "Su reclamo fue registrado correctamente.");
    }
}

