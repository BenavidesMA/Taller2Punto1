/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.util.List;
import java.util.ArrayList;

/**
 *
 * @author Miguel
 */
public class Competencia {

    private String nombreEvento;
    private List<Equipo> equipos;

    public Competencia(String nombreEvento) {
        this.nombreEvento = nombreEvento;
        this.equipos = new ArrayList<>();
    }

    public void agregarEquipo(Equipo e) {
        equipos.add(e);
    }

    public String generarReporte() {
    String texto = "--- REPORTE DE LA COMPETENCIA: " + nombreEvento + " ---\n";
    texto += "Cantidad de equipos: " + equipos.size() + "\n\n";
    
    for (Equipo e : equipos) {
        texto += e.obtenerDatosEquipo() + "\n";
    }
    
    return texto;
}

}
