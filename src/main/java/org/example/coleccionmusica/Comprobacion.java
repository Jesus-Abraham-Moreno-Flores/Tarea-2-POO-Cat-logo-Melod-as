package org.example.coleccionmusica;

import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Comprobacion {
    public static String[] generos = {"romantica","infantil","ranchera","pop","disco","clasica",
            "rock","cumbia","regional","metal","reggaeton", "rap", "electronica"};

    Scanner leerCadenas = new Scanner(System.in);
    Scanner leerNumeros = new Scanner(System.in);
    Catalogo catalogo = new Catalogo();

    public void capturarMelodias(){
        Melodia melodia;
        System.out.println("Ingrese el nombre de la melodia: ");
        String nombre = leerCadenas.nextLine();
        System.out.println("Ingrese el compositor: ");
        String compositor = leerCadenas.nextLine();
        System.out.println("Seleccione el genero: ");
        for(int i = 0; i < Comprobacion.generos.length; i++){
            System.out.println((i + 1) + ". " + generos[i]);
        }
        int indice =  leerNumeros.nextInt();
        System.out.println("Ingrese el cantante: ");
        String cantante = leerCadenas.nextLine();
        System.out.println("Ingrese el año de grabación: ");
        int anioDeGrabacion = leerNumeros.nextInt();
        System.out.println("Ingrese el precio: ");
        float precio = leerNumeros.nextFloat();
        System.out.println("Ingrese el formato: mp3, oop, wav ");
        String formato = leerCadenas.nextLine();

        Melodia nuevaMelodia = new Melodia(nombre, compositor, Comprobacion.generos[--indice], cantante, anioDeGrabacion,
                precio, formato);

        boolean agregado = catalogo.agregarMelodias(nuevaMelodia);
        if (agregado) {
            System.out.println("Melodía agregada correctamente.");
        } else {
            System.out.println("Ya existe una versión de esta melodía con el mismo cantante y año de grabación.");
        }

    }

    public void mostrarMelodias(){
        System.out.println("Catalogo de melodias: ");
        System.out.println(catalogo.getListaMelodias());
    }

    public void mostrarPrecioMelodias(){
        System.out.println("Precio total de la coleccion es: " + catalogo.getPrecioMelodias());
        System.out.println("Precio total de la coleccion es: " + catalogo.precioMelodias());
    }

    public void mostrarCantantesMelodias(){
        System.out.println("Cantantes de mi colección: ");
        System.out.println(catalogo.getCantantesMelodias().stream()
                .map(String::toLowerCase)
                .distinct()
                .collect(Collectors.toList()));
    }

    public void mostrarGenerosMelodias(){
        System.out.println("Géneros de mis melodias: ");
        System.out.println(catalogo.getGenerosMelodias().stream()
                .map(String::toLowerCase)
                .distinct()
                .collect(Collectors.toList()));
    }

    public void eliminarMelodia() {
        List<String> nombres = catalogo.getNombreMelodias();

        if (nombres.isEmpty()) {
            System.out.println("No hay melodías para eliminar.");
            return;
        }

        System.out.println("Selecciona la melodía que deseas eliminar:");
        for (int i = 0; i < nombres.size(); i++) {
            System.out.println((i + 1) + ". " + nombres.get(i));
        }

        int opcion = leerNumeros.nextInt();
        int indice = opcion - 1;

        if (indice < 0 || indice >= nombres.size()) {
            System.out.println("Opción inválida.");
            return;
        }

        String nombreMelodia = nombres.get(indice);

        boolean eliminada = catalogo.eliminarMelodia(nombreMelodia);

        if (eliminada) {
            System.out.println("Melodía eliminada correctamente.");
        } else {
            System.out.println("No se pudo eliminar la melodía.");
        }
    }

    public void mostrarDatosMelodia() {
        List<String> nombres = catalogo.getNombreMelodias();

        if (nombres.isEmpty()) {
            System.out.println("No hay melodías en la colección.");
            return;
        }

        System.out.println("Selecciona la melodía que deseas consultar:");
        for (int i = 0; i < nombres.size(); i++) {
            System.out.println((i + 1) + ". " + nombres.get(i));
        }

        int opcion = leerNumeros.nextInt();
        int indice = opcion - 1;

        Melodia melodiaSeleccionada = catalogo.getMelodia(indice);

        if (melodiaSeleccionada == null) {
            System.out.println("Opción inválida.");
            return;
        }

        System.out.println("\n--- Datos de la Melodía ---");
        System.out.println(melodiaSeleccionada.toString());
    }

    public void corregirMelodia() {
        List<String> nombres = catalogo.getNombreMelodias();

        if (nombres.isEmpty()) {
            System.out.println("No hay melodías para corregir.");
            return;
        }

        System.out.println("Selecciona la melodía que deseas corregir:");
        for (int i = 0; i < nombres.size(); i++) {
            System.out.println((i + 1) + ". " + nombres.get(i));
        }

        int opcion = leerNumeros.nextInt();
        leerNumeros.nextLine();
        int indice = opcion - 1;

        if (indice < 0 || indice >= nombres.size()) {
            System.out.println("Opción inválida.");
            return;
        }

        Melodia melodia = catalogo.getMisMelodias().get(indice);

        System.out.println("\n--- Modo edición de la melodía ---");
        System.out.println(melodia.toString());

        System.out.println("Ingrese los nuevos valores. Para mantener el valor actual, presiona Enter.");

        System.out.print("Nombre (" + melodia.getNombre() + "): ");
        String nombre = leerCadenas.nextLine();
        if (!nombre.isEmpty()) melodia.setNombre(nombre);

        System.out.print("Compositor (" + melodia.getCompositor() + "): ");
        String compositor = leerCadenas.nextLine();
        if (!compositor.isEmpty()) melodia.setCompositor(compositor);

        System.out.print("Cantante (" + melodia.getCantante() + "): ");
        String cantante = leerCadenas.nextLine();
        if (!cantante.isEmpty()) melodia.setCantante(cantante);

        System.out.println("Seleccione el género actual (" + melodia.getGenero() + "): ");
        for(int i = 0; i < Comprobacion.generos.length; i++){
            System.out.println((i + 1) + ". " + generos[i]);
        }
        String generoInput = leerCadenas.nextLine();
        if (!generoInput.isEmpty()) {
            try {
                int generoIndex = Integer.parseInt(generoInput) - 1;
                if (generoIndex >= 0 && generoIndex < generos.length) {
                    melodia.setGenero(generos[generoIndex]);
                }
            } catch (NumberFormatException e) {
                System.out.println("Género no cambiado.");
            }
        }

        System.out.print("Año de grabación (" + melodia.getAñoDeGrabacion() + "): ");
        String anioInput = leerCadenas.nextLine();
        if (!anioInput.isEmpty()) {
            try {
                int anio = Integer.parseInt(anioInput);
                melodia.setAñoDeGrabacion(anio);
            } catch (NumberFormatException e) {
                System.out.println("Año no cambiado.");
            }
        }

        System.out.print("Precio (" + melodia.getPrecio() + "): ");
        String precioInput = leerCadenas.nextLine();
        if (!precioInput.isEmpty()) {
            try {
                float precio = Float.parseFloat(precioInput);
                melodia.setPrecio(precio);
            } catch (NumberFormatException e) {
                System.out.println("Precio no cambiado.");
            }
        }

        System.out.print("Formato (" + melodia.getFormato() + "): ");
        String formato = leerCadenas.nextLine();
        if (!formato.isEmpty()) melodia.setFormato(formato);

        System.out.println("\nMelodía actualizada correctamente.");
        System.out.println(melodia.toString());
    }


}
