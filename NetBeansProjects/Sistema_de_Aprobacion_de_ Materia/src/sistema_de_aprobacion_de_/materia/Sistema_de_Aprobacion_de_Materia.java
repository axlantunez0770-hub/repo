/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistema_de_aprobacion_de_.materia;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class Sistema_de_Aprobacion_de_Materia {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.print("Ingrese el nombre del estudiante: ");
        String nom_estudiante = teclado.nextLine();

        System.out.print("Ingrese la calificacion del primer parcial: ");
        double parcial_l = teclado.nextDouble();

        System.out.print("Ingrese la calificacion del segundo parcial: ");
        double parcial_2 = teclado.nextDouble();

        double promedio = (parcial_l + parcial_2) / 2.0;
        
        System.out.println("\nResultados para " + nom_estudiante);
        System.out.println("Promedio final: " + promedio);

        if (promedio >= 65.0) {
            System.out.println("Estado: Aprobado");
        } else {
            System.out.println("Estado: Reprobado");
        }
    }
}