/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Vista;
import Modelo.Competencia;
import Modelo.CompetidorNoReconocido;
import Modelo.CompetidorReconocido;
import Modelo.Equipo;
import javax.swing.*;
/**
 *
 * @author Miguel
 */
public class Taller2Punto1 {

    public static void main(String[] args) {
        System.out.println("Punto 1");
        Competencia mundialCali = new Competencia("Mundial de Ciclismo de Pista - Cali 2025");

        Equipo colombia = new Equipo("Colombianos Team", "Colombia");
        Equipo francia = new Equipo("France Cyclists", "Francia");
        
        CompetidorReconocido cr1 = new CompetidorReconocido("Miguel Benavides", 18, "Colombia", 10, 1.85, 70, "Nike");
        CompetidorReconocido cr2 = new CompetidorReconocido("Louis Martin", 23, "Francia", 12, 1.77, 69, "Louis Vouitton");
        CompetidorNoReconocido c1 = new CompetidorNoReconocido("Edwin Gallego", 22, "Colombia", 15, 1.80, 72);
        CompetidorNoReconocido c2 = new CompetidorNoReconocido("Pierre Bonaparte", 25, "Francia", 8, 1.82, 74);
        
        colombia.agregarCompetidor(new CompetidorNoReconocido("Carlos Gómez", 20, "Colombia", 20, 1.79, 73));
        colombia.agregarCompetidor(cr1);
        colombia.agregarCompetidor(c1);

        francia.agregarCompetidor(cr2);
        francia.agregarCompetidor(c2);

        mundialCali.agregarEquipo(colombia);
        mundialCali.agregarEquipo(francia);

        cr1.actualizarRanking(200);
        c1.actualizarRanking(400);
        
        mundialCali.generarReporte();
        
        JOptionPane.showMessageDialog(null, mundialCali.generarReporte());

    }
}
