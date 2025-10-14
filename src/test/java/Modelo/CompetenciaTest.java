/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Miguel
 */
public class CompetenciaTest {
    
   
    @Test
    public void testCompetencia() {
        //Se crean competidores
        Competidor c1 = new Competidor("Miguel", 20, "Colombia", 10, 1.78, 70);
        Competidor c2 = new Competidor("Juan", 25, "Colombia", 15, 1.80, 72);

        //Se crea un equipo y se agregan competidores
        Equipo equipo = new Equipo("Team Colombia", "Colombia");
        equipo.agregarCompetidor(c1);
        equipo.agregarCompetidor(c2);

        //Se crea la competencia y luego se agrega el equipo
        Competencia competencia = new Competencia("Mundial de Ciclismo Cali");
        competencia.agregarEquipo(equipo);

        //Se actualiza el ranking de un competidor
        c1.actualizarRanking(200);

        //Se verifica todo
        String reporte = competencia.generarReporte();

        assertTrue(reporte.contains("Team Colombia"));
        assertTrue(reporte.contains("Miguel"));
        assertTrue(reporte.contains("Colombia"));
        assertTrue(c1.getRankingMundial() < 10); // (El ranking deberia mejorar)
    }
}
