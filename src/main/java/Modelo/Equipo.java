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
public class Equipo {

    private String nombre;
    private String pais;
    private List<Competidor> competidores;

    public Equipo(String nombre, String pais) {
        this.nombre = nombre;
        this.pais = pais;
        this.competidores = new ArrayList<>();
    }

    public void agregarCompetidor(Competidor c) {
        competidores.add(c);
    }

    public void agregarCompetidor(String nombre, int edad, String pais, int ranking, double estatura, double peso) {
        Competidor c = new Competidor(nombre, edad, pais, ranking, estatura, peso);
        competidores.add(c);
    }

    public String obtenerDatosEquipo() {
        String texto = "Equipo: " + nombre + " (" + pais + ")\n";
        texto += "Competidores:\n";

        for (Competidor c : competidores) {
            texto += " - " + c.obtenerDatos() + "\n";
        }

        return texto;
    }

    public String getNombre() {
        return nombre;
    }
}
