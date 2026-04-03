/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.veterinaria;
import java.util.*;
import java.io.*;
/**
 *
 * @author Agustin
 */


public class GestionClinica {
   
    private LinkedList<Animal> pacientes;

    public GestionClinica() {
        pacientes = new LinkedList<>();
    }

    public void agregarPaciente(Animal a) {
        pacientes.add(a);
    }

    public void mostrarPacientes() {
        
        for (Animal a : pacientes) {
            System.out.println(a.toString());
            a.emitirSonido(); 
            
            
            if (a instanceof Perro) {
                ((Perro) a).jugar(); 
            }
        }
    }

    public void guardarDatos(String archivo) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(archivo))) {
            oos.writeObject(pacientes);
            System.out.println("Datos guardados exitosamente.");
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    // Deserialización: recuperar el objeto original del disco
    @SuppressWarnings("unchecked")
    public void cargarDatos(String archivo) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))) {
            pacientes = (LinkedList<Animal>) ois.readObject();
            System.out.println("Datos cargados exitosamente.");
        } catch (Exception e) {
            System.out.println("No se encontraron datos previos.");
        }
    }
}
