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
public class CompetidorTest {
     private Competidor competidor;

    @BeforeEach
    void setUp() {
        competidor = new Competidor("Miguel Benavides", 18, "Colombia", 10, 1.78, 70); 
        competidor.setPuntos(500);
    }

    @Test
    void testActualizarRanking_SumarPuntos() {
        competidor.actualizarRanking(200);
        assertEquals(700, competidor.getPuntos());
    }
    
}
