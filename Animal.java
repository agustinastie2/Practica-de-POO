/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.veterinaria;

import java.io.Serializable;

// Implementamos Serializable para permitir el guardado en disco 
public abstract class Animal implements Serializable {
    private String nombre; 
    private int edad;
    
    
    private static int contadorPacientes = 0;

   
    

    protected Historial registro;

    public Animal(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
        this.registro = new Historial();
        contadorPacientes++; 
    }

    
    public abstract void emitirSonido();

    
    public String getNombre() { return nombre; }
    public static int getTotalPacientes() { return contadorPacientes; }
    
    
    @Override
    public String toString() {
        return "Paciente: " + nombre + " | Edad: " + edad;
    }
}