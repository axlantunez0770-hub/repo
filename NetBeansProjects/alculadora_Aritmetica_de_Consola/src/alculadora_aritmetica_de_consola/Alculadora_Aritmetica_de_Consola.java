/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package alculadora_aritmetica_de_consola;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class Alculadora_Aritmetica_de_Consola {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int num1;
        int num2;
        char operador;
        double resultado = 0;

        System.out.print("Ingrese el primer numero: ");
        num1 = teclado.nextInt();

        System.out.print("Ingrese el segundo numero: ");
        num2 = teclado.nextInt();

        System.out.print("Ingrese el operador (+, -, *, /, %): ");
        operador = teclado.next().charAt(0);

        switch (operador) {

            case '+':
                resultado = num1 + num2;
                System.out.println("Resultado: " + resultado);
                break;

            case '-':
                resultado = num1 - num2;
                System.out.println("Resultado: " + resultado);
                break;

            case '*':
                resultado = num1 * num2;
                System.out.println("Resultado: " + resultado);
                break;

            case '/':
                if (num2 == 0) {
                    System.out.println("No se puede dividir entre cero");
                } else {
                    resultado = (double) num1 / num2;
                    System.out.println("Resultado: " + resultado);
                }
                break;

            case '%':
                if (num2 == 0) {
                    System.out.println("No se puede usar modulo con cero");
                } else {
                    resultado = num1 % num2;
                    System.out.println("Resultado: " + resultado);
                }
                break;

            default:
                System.out.println("Operador no reconocido");
        }

        teclado.close();
    }
}
