package org.example;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.ArrayList;
import java.util.List;

// Indica que esta clase sera el elemento raiz del XML
@XmlRootElement(name = "Libreria")
public class Libreria {

    private String nombre;                 // Nombre de la libreria
    private String lugar;                  // Lugar o ubicacion
    private List<Libro> libros = new ArrayList<Libro>(); // Lista de libros dentro de la libreria

    public Libreria() {                    // Constructor vacio requerido por JAXB
    }

    public Libreria(String nombre, String lugar) { // Constructor con parametros
        this.nombre = nombre;
        this.lugar = lugar;
    }

    public String getNombre() {            // Devuelve el nombre
        return nombre;
    }

    public void setNombre(String nombre) { // Asigna el nombre
        this.nombre = nombre;
    }

    public String getLugar() {             // Devuelve el lugar
        return lugar;
    }

    public void setLugar(String lugar) {   // Asigna el lugar
        this.lugar = lugar;
    }

    // Indica que la lista de libros se agrupa dentro del nodo <Libros>
    @XmlElementWrapper(name = "Libros")
    // Cada elemento de la lista sera un nodo <Libro>
    @XmlElement(name = "Libro")
    public List<Libro> getLibros() {       // Devuelve la lista de libros
        return libros;
    }

    public void setLibros(List<Libro> libros) { // Asigna la lista completa de libros
        this.libros = libros;
    }

    @Override
    public String toString() {             // Devuelve un texto con los datos de la libreria y sus libros
        StringBuilder sb = new StringBuilder(); // Constructor de cadenas eficiente
        sb.append("---------------------------------------- Libreria" + "\n"); // Encabezado
        sb.append("Lugar: " + lugar + "\n");   // Muestra el lugar
        sb.append("Nombre: " + nombre + "\n"); // Muestra el nombre
        sb.append("---------------------------------------- Libros" + "\n"); // Separador de libros

        for (Libro libro : libros) {           // Recorre todos los libros
            sb.append(libro.toString2() + "\n"); // Llama al metodo toString2() de cada libro
        }

        return sb.toString();                  // Devuelve el texto final
    }
}
