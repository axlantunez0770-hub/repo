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
        String nom_estudiante = "a";
        double examen_1 = 0;
        double examen_2 = 0;
        double promedio = 0;
        
        System.out.print("Ingrese el nombre del estudiante: ");
        nom_estudiante = teclado.nextLine();

        System.out.print("Ingrese la calificacion del primer examen: ");
        examen_1 = teclado.nextDouble();

        System.out.print("Ingrese la calificacion del segundo examen: ");
        examen_2 = teclado.nextDouble();

        promedio = (examen_1 + examen_2) / 2.0;
        
        System.out.println("\nResultados para " + nom_estudiante);
        System.out.println("Promedio final: " + promedio);

        if (promedio >= 65.0) {
            System.out.println("Estado: Aprobado");
        } else {
            System.out.println("Estado: Reprobado");
        }
    }
}