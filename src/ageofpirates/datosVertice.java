/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ageofpirates;

import java.io.Serializable;

/**
 *
 * @author LuisF
 */
public class datosVertice implements Serializable{
    public int fila;
    public int columna;
    public int tipo;
    public String name;

    public datosVertice(int fila, int columna, int tipo) {
        this.fila = fila;
        this.columna = columna;
        this.tipo = tipo;
    }
    
}
