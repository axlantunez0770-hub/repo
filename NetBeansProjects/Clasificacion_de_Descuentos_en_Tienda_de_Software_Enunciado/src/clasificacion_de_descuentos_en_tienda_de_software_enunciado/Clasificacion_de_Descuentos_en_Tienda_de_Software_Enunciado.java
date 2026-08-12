/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clasificacion_de_descuentos_en_tienda_de_software_enunciado;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class Clasificacion_de_Descuentos_en_Tienda_de_Software_Enunciado {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String usuario = "a";
        String membresia = "a";
        double precio = 0;
        double total = 0;
        int edad = 0;
        int descuento = 0;

        System.out.println("--- Bienvenido a software.shop ---");

        System.out.print("\nPor favor, ingrese su usuario: ");
        usuario = teclado.nextLine();

        System.out.print("\nCual es el precio a pagar, " + usuario + "?: ");
        precio = teclado.nextDouble();

        System.out.print("\nIngrese su edad, " + usuario + ": ");
        edad = teclado.nextInt();
        teclado.nextLine();

        System.out.print("\nPosee alguna membresia? (S/N): ");
        membresia = teclado.nextLine().toUpperCase();

        if (edad >= 18) {

            if (edad > 65) {
                descuento += 10;
            }

            if (membresia.equals("S")) {
                descuento += 10;
            }

        } else {

            if (membresia.equals("S") && edad > 12) {
                descuento += 15;
            }
        }

        total = precio - (precio * descuento / 100);

        System.out.println("\n--- RESUMEN DE COMPRA ---");
        System.out.println("Usuario: " + usuario);
        System.out.println("Precio original: " + precio);
        System.out.println("Descuento aplicado: " + descuento + "%");
        System.out.println("Nuevo total a pagar: " + total);

        teclado.close();
    }
}
