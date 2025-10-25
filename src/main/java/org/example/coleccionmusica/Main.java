package org.example.coleccionmusica;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int op;
        Comprobacion comp =  new Comprobacion();
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("=============== MENU ===============");
            System.out.println("1. Ingresar melodia al catologo");
            System.out.println("2. Mostrar el catalogo de melodias");
            System.out.println("3. Precio total de la coleccion");
            System.out.println("4. Cantantes de la coleccion");
            System.out.println("5. Géneros de la colección");
            System.out.println("6. Eliminar una melodía");
            System.out.println("7. Mostrar datos de una melodía");
            System.out.println("8. Modificar datos de una melodía");
            System.out.println("9. Salir");

            op = sc.nextInt();
            switch (op) {
                case 1:
                    comp.capturarMelodias(); break;
                case 2:
                    comp.mostrarMelodias(); break;
                case 3:
                    comp.mostrarPrecioMelodias(); break;
                case 4:
                    comp.mostrarCantantesMelodias(); break;
                case 5:
                    comp.mostrarGenerosMelodias(); break;
                case 6:
                    comp.eliminarMelodia(); break;
                case 7:
                    comp.mostrarDatosMelodia(); break;
                case 8:
                    comp.corregirMelodia(); break;
            }
        }while(op != 9);

    }
}
