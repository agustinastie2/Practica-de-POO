/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.veterinaria;

/**
 *
 * @author Agustin
 */
public class Veterinaria {

    public static void main(String[] args) {
        GestionClinica miClinica = new GestionClinica();
        
       
        miClinica.cargarDatos("veterinaria.dat");

        
        Perro p = new Perro("Doggy", 5);
        Gato g = new Gato("Pelusa", 3);

        
        miClinica.agregarPaciente(p);
        miClinica.agregarPaciente(g);

        System.out.println("--- Reporte de Pacientes ---");
        miClinica.mostrarPacientes();
        
        System.out.println("\nTotal histórico de pacientes: " + Animal.getTotalPacientes()); // Acceso estático [cite: 454]

        // Guardar antes de salir
        miClinica.guardarDatos("veterinaria.dat");
    }
}
