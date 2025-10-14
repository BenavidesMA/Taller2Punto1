/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Miguel
 */
public class CompetidorReconocido extends Competidor{
     
    private String patrocinador;

    public CompetidorReconocido(String nombre, int edad, String pais, int rankingMundial, double estatura, double peso, String patrocinador) {
        super(nombre, edad, pais, rankingMundial, estatura, peso);
        this.patrocinador = patrocinador;
    }
    
    @Override
    public String obtenerDatos() {
        return super.obtenerDatos() + ", Patrocinador: " + patrocinador;
    }

    public String getPatrocinador() {
        return patrocinador;
    }

    public void setPatrocinador(String patrocinador) {
        this.patrocinador = patrocinador;
    }
    
}
