/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.veterinaria;

/**
 *
 * @author Agustin
 */
public class Perro extends Animal implements Vacunable {
    
    public Perro(String nombre, int edad) {
        super(nombre, edad); 
    }

    @Override
    public void emitirSonido() {
        System.out.println("¡Guau! ¡Guau!");
    }

    @Override
    public void aplicarVacuna() {
        System.out.println("Aplicando vacuna a: " + getNombre());
    }
    
    public void jugar() {
        System.out.println(getNombre() + " está persiguiendo una pelota.");
    }
}