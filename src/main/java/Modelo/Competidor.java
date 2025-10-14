/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Miguel
 */
public class Competidor {
    private String nombre;
    private int edad;
    private String pais;
    private int rankingMundial;
    private double estatura;
    private double peso;
    private int puntos;

    public Competidor(String nombre, int edad, String pais, int rankingMundial, double estatura, double peso) {
        this.nombre = nombre;
        this.edad = edad;
        this.pais = pais;
        this.rankingMundial = rankingMundial;
        this.estatura = estatura;
        this.peso = peso;
        this.puntos = 0; 
    }

    
    public void actualizarRanking(int puntosObtenidos) {
        this.puntos += puntosObtenidos;
        if (puntos > 0) {
            this.rankingMundial = Math.max(1, rankingMundial - (puntos / 100)); 
        }
    }

    public String obtenerDatos() {
        return "Nombre: " + nombre +
               ", Edad: " + edad +
               ", País: " + pais +
               ", Ranking mundial: " + rankingMundial +
               ", Estatura: " + estatura +
               " m, Peso: " + peso +
               " kg, Puntos: " + puntos;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPuntos() {
        return puntos;
    }

    public int getRankingMundial() {
        return rankingMundial;
    }

    public int getEdad() {
        return edad;
    }

    public String getPais() {
        return pais;
    }
 
    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }
}
