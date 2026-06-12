/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Composite;

/**
 *
 * @author DAVID
 */
import java.util.ArrayList;
import java.util.List;

// Compuesto: Representa un Área o un equipo que puede contener otros componentes
public class Area implements ComponenteOrganizacion {
    private String idArea;
    private String nombreArea;
    private List<ComponenteOrganizacion> componentes = new ArrayList<>();

    public Area(String idArea, String nombreArea) {
        this.idArea = idArea;
        this.nombreArea = nombreArea;
    }

    public void agregar(ComponenteOrganizacion componente) {
        componentes.add(componente);
    }

    public void eliminar(ComponenteOrganizacion componente) {
        componentes.remove(componente);
    }

    @Override
    public String getId() {
        return idArea;
    }

    @Override
    public void mostrarEstructura() {
        System.out.println("\n[ÁREA: " + nombreArea + " (" + idArea + ")]");
        for (ComponenteOrganizacion componente : componentes) {
            componente.mostrarEstructura();
        }
    }
}