package com.mycompany.veterinaria;


import java.io.Serializable;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Agustin
 */
public class Historial implements Serializable {
        private String observacion;
        public void setObservacion(String obs) { 
            this.observacion = obs;
        }
        public String getObservacion() { return observacion; }
    }
