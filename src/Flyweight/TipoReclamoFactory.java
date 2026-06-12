/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Flyweight;

import java.util.HashMap;
import java.util.Map;
/**
 *
 * @author DAVID
 */
// Flyweight Factory: Asegura que solo exista una instancia por tipo
public class TipoReclamoFactory {
    // Caché para almacenar las instancias únicas
    private static final Map<String, TipoReclamoFlyweight> cache = new HashMap<>();

    public static TipoReclamoFlyweight getTipoReclamo(String nombre) {
        if (!cache.containsKey(nombre)) {
            // Si no existe, lo crea e inicializa (costoso)
            String sla = nombre.equals("FACTURACIÓN") ? "48h" : "24h";
            cache.put(nombre, new TipoReclamoConcreto(nombre, sla));
        }
        // Devuelve la instancia compartida
        return cache.get(nombre);
    }
}
