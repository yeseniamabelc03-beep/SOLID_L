/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication1;

import java.util.Scanner;

/**
 *
 * @author USER
 */
public class JavaApplication1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("=== MENU ===");
            System.out.println("1. Calcular area de rectangulo");
            System.out.println("2. Calcular area de Cuadrado");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el ancho: ");
                    double ancho = sc.nextDouble();
                    System.out.print("Ingrese el alto: ");
                    double alto = sc.nextDouble();
                    Figura rectangulo = new Rectangulo(ancho, alto);
                    System.out.println("Area del rectangulo: " + rectangulo.calcularArea());
                    break;

                case 2:
                    System.out.print("Ingrese el lado: ");
                    double lado = sc.nextDouble();
                    Figura cuadrado = new Cuadrado(lado);
                    System.out.println("Area del cuadrado: " + cuadrado.calcularArea());
                    break;

                case 3: break;
                default:
                    System.out.println("Opcion invalida");
            }
        } while (opcion != 3);

    }
    
}
