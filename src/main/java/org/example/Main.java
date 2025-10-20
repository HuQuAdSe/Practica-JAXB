package org.example;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
import java.util.*;


public class Main {

    public static void main(String[] args) {

        // Creamos un objeto Libreria con nombre y ubicacion
        Libreria lib = new Libreria("Las hojas", "Getafe");

        // Agregamos algunos libros iniciales a la libreria
        lib.getLibros().add(new Libro("Cervantes", "Quijote", "El barco de Vapor", "120", "1234"));
        lib.getLibros().add(new Libro("Fernando Rojas", "La celestina", "Anaya", "130", "1235"));

        // Verificamos si ya existe el archivo XML al iniciar
        File ficheroXML = new File("libreria.xml");

        // Si no existe, lo creamos una sola vez al principio
        if (!ficheroXML.exists()) {
            try {
                JAXBContext contexto = JAXBContext.newInstance(Libreria.class);
                Marshaller m = contexto.createMarshaller();
                m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
                m.marshal(lib, ficheroXML);
                System.out.println("Archivo 'libreria.xml' creado por primera vez.");
            } catch (JAXBException e) {
                System.out.println("Error al crear el archivo XML inicial: " + e.getMessage());
            }
        } else {
            System.out.println("Archivo 'libreria.xml' ya existe, no se sobreescribe.");
        }

        // Creamos el Scanner para leer lo que el usuario escriba por consola
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        // Bucle principal del menu
        while (opcion != 4) {

            // Mostramos las opciones del menu
            System.out.println("\n===== MENU LIBRERIA =====");
            System.out.println("1. Mostrar titulos del archivo XML");
            System.out.println("2. Buscar libros por autor");
            System.out.println("3. Agregar un nuevo libro al XML");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opcion: ");

            // Intentamos leer la opcion elegida
            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opcion no valida. Intente de nuevo.");
                continue;
            }

            // Segun la opcion, se ejecuta un metodo diferente
            switch (opcion) {

                // === OPCION 1: Mostrar titulos ===
                case 1:
                    if (ficheroXML.exists()) {
                        mostrarTitulos(ficheroXML);
                    } else {
                        System.out.println("No existe el archivo 'libreria.xml'.");
                    }
                    break;

                // === OPCION 2: Buscar libros por autor ===
                case 2:
                    try {
                        if (!ficheroXML.exists()) {
                            System.out.println("No existe el archivo 'libreria.xml'.");
                            break;
                        }
                        JAXBContext contexto = JAXBContext.newInstance(Libreria.class);
                        Unmarshaller um = contexto.createUnmarshaller();
                        Libreria libreriaGetafe = (Libreria) um.unmarshal(ficheroXML);
                        buscarLibros(libreriaGetafe);
                    } catch (Exception e) {
                        System.out.println("Error al leer el XML: " + e.getMessage());
                    }
                    break;

                // === OPCION 3: Agregar libro ===
                case 3:
                    agregarLibro(ficheroXML);
                    break;

                // === OPCION 4: Salir ===
                case 4:
                    System.out.println("Saliendo del programa...");
                    break;

                // === Cualquier otra opcion ===
                default:
                    System.out.println("Opcion invalida. Intente otra vez.");
            }
        }

        sc.close();
    }

    // ===============================================================
    // === METODO 1: Mostrar titulos del archivo XML ================
    // ===============================================================
    public static void mostrarTitulos(File ficheroXML) {
        try (BufferedReader br = new BufferedReader(new FileReader(ficheroXML))) {
            String linea;
            System.out.println("\nTitulos encontrados:");
            while ((linea = br.readLine()) != null) {
                if (linea.contains("<titulo>")) {
                    System.out.println(linea.trim());
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    // ===============================================================
    // === METODO 2: Buscar libros por autor =========================
    // ===============================================================
    public static void buscarLibros(Libreria libreriaGetafe) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese nombre del autor: ");
        String nombreAutor = sc.nextLine().trim().toLowerCase();

        boolean encontrado = false;

        for (Libro libro : libreriaGetafe.getLibros()) {
            if (libro.getAutor().toLowerCase().equals(nombreAutor)) {
                System.out.println(libro.toString2());
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontraron libros de ese autor.");
        }
    }

    // ===============================================================
    // === METODO 3: Agregar un libro solo si ya existe el XML ======
    // ===============================================================
    public static void agregarLibro(File ficheroXML) {

        try {
            // Primero cargamos la libreria existente desde el XML (si existe)
            Libreria libreriaGetafe;
            JAXBContext contexto = JAXBContext.newInstance(Libreria.class);
            Unmarshaller um = contexto.createUnmarshaller();

            if (ficheroXML.exists()) {
                libreriaGetafe = (Libreria) um.unmarshal(ficheroXML);
            } else {
                // Si no existe, creamos una nueva libreria vacia
                libreriaGetafe = new Libreria("Las hojas", "Getafe");
            }

            // Pedimos los datos del nuevo libro al usuario
            Scanner sc = new Scanner(System.in);
            System.out.print("Autor: ");
            String autor = sc.nextLine();
            System.out.print("Titulo: ");
            String titulo = sc.nextLine();
            System.out.print("Editorial: ");
            String editorial = sc.nextLine();
            System.out.print("Precio: ");
            String precio = sc.nextLine();
            System.out.print("ISBN: ");
            String isbn = sc.nextLine();

            // Agregamos el libro a la lista
            libreriaGetafe.getLibros().add(new Libro(autor, titulo, editorial, precio, isbn));

            // Creamos el marshaller para guardar los cambios
            Marshaller m = contexto.createMarshaller();
            m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
            m.marshal(libreriaGetafe, ficheroXML);

            System.out.println("Libro agregado y XML actualizado correctamente.");

        } catch (Exception e) {
            System.out.println("Error al agregar libro: " + e.getMessage());
        }
    }
}
