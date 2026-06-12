/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main_simulacion;
import java.util.HashMap;
import java.util.Map;
/**
 *
 * @author DAVID
 */
class ReclamoRepositoryMock implements IReclamoRepository {
    private final Map<String, ReclamoMock> db = new HashMap<>();

    @Override
    public void guardar(ReclamoMock reclamo) {
        db.put(reclamo.getId(), reclamo);
        System.out.println("[MOCK-DB]: Reclamo " + reclamo.getId() + " registrado como: " + reclamo.getEstado());
    }

    @Override
    public void actualizarEstado(String id, String estado) {
        if (db.containsKey(id)) {
            db.get(id).setEstado(estado);
            // El patrón Observer se dispararía aquí por el cambio de estado.
            System.out.println("   [OBSERVER]: Notificando cambio de estado de " + id + " a " + estado + ".");
        }
    }
    
    @Override
    public ReclamoMock buscarPorId(String id) {
        return db.get(id);
    }
}
