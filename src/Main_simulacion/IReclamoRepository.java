/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Main_simulacion;

/**
 *
 * @author DAVID
 */
public interface IReclamoRepository {
    void guardar(ReclamoMock reclamo);
    void actualizarEstado(String id, String estado);
    ReclamoMock buscarPorId(String id);
}
