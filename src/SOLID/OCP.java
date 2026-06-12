/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package SOLID;

class ReclamoOCP {
    private final String id;
    private final String tipo;

    public ReclamoOCP(String id, String tipo) {
        this.id = id;
        this.tipo = tipo;
    }

    public String getId() { return id; }
    public String getTipo() { return tipo; }
}

interface ClasificadorReclamo {
    boolean aplicaA(ReclamoOCP reclamo);
    void procesar(ReclamoOCP reclamo);
}

class ClasificadorFacturacion implements ClasificadorReclamo {
    @Override
    public boolean aplicaA(ReclamoOCP r) { return r.getTipo().equalsIgnoreCase("facturacion"); }
    @Override
    public void procesar(ReclamoOCP r) { System.out.println("💰 Procesando reclamo de facturación: " + r.getId()); }
}

class ClasificadorTecnico implements ClasificadorReclamo {
    @Override
    public boolean aplicaA(ReclamoOCP r) { return r.getTipo().equalsIgnoreCase("tecnico"); }
    @Override
    public void procesar(ReclamoOCP r) { System.out.println("🔧 Procesando reclamo técnico: " + r.getId()); }
}

public class OCP {
    public static void main(String[] args) {
        ReclamoOCP reclamo = new ReclamoOCP("R002", "tecnico");

        ClasificadorReclamo[] clasificadores = {
            new ClasificadorFacturacion(),
            new ClasificadorTecnico()
        };

        for (ClasificadorReclamo c : clasificadores) {
            if (c.aplicaA(reclamo)) {
                c.procesar(reclamo);
                break;
            }
        }
    }
}
