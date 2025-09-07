/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.temperaturas;

/**
 *
 * @author User
 */
import java.util.Random;
public class TEMPERATURAS {

    public static void main(String[] args) {
        
        String[] ciudades = {"QUITO", "GUAYAQUIL"};
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        int numSemanas = 2;
        double[][][] temperaturas = new double[ciudades.length][dias.length][numSemanas];

        Random rand = new Random();
        for (int i = 0; i < ciudades.length; i++) {
            for (int d = 0; d < dias.length; d++) {
                for (int s = 0; s < numSemanas; s++) {
                    temperaturas[i][d][s] = 16 + rand.nextInt(21); 
                }
            }
        }

        for (int i = 0; i < ciudades.length; i++) {
            System.out.println("\nPromedios de " + ciudades[i] + ":");
            
            for (int s = 0; s < numSemanas; s++) {
                double suma = 0;
                
                for (int d = 0; d < dias.length; d++) {
                    suma += temperaturas[i][d][s];
                }
                
                double promedio = suma / dias.length;
                System.out.println("  Semana " + (s + 1) + ": " + String.format("%.2f", promedio) + " C");
            }
        }
    }
}
