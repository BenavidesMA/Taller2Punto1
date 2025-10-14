/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Miguel
 */
public class CompetidorNoReconocido extends Competidor{
    
    public CompetidorNoReconocido(String nombre, int edad, String pais, int rankingMundial, double estatura, double peso) {
        super(nombre, edad, pais, rankingMundial, estatura, peso);
    }
    
     @Override
    public String obtenerDatos() {
        return super.obtenerDatos() + " (Sin patrocinador)";
    }
}
