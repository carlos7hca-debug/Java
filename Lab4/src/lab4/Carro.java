/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab4;

import static java.lang.reflect.Array.get;

/**
 *
 * @author carlo
 */
public class Carro extends Vehiculo {
    
    private static final double KILOMETRAJE = 50000.0;
    
    private int puertas;
    private String traccion;
    private int pasajeros;
    private boolean nuevo = true;
    private String[] extras;
    
    public Carro() {
        super(4);
    }
    
    public Carro(String marca, String modelo) {
        super(marca, modelo, 4);
    }
    
    public Carro(int año,String marca, String modelo) {
        super(marca, modelo, 4);
        this.año = año;
    } 
    
    public int getPuertas() {
        return puertas;
    }
    
    public void setPuertas(int puertas) {
        this.puertas = puertas;
    }
    
    public String getTraccion() {
        return traccion;
    }
    
    public void setTraccion(String traccion) {
        this.traccion = traccion;
    }
    
    public int getPasajeros() {
        return pasajeros;
    }
    
    public void setPasajeros(int pasajeros) {
        this.pasajeros = pasajeros;
    }
    
    public String[] getExtras() {
        return extras;
    }
    
    public void setExtras(String[] extras) {
        this.extras = extras;
    }
    
    @Override
    public String toString() {
        return "Carro{" + "marca=" + super.getMarca() + ", modelo=" + super.getModelo()+ ", a\u00f1o=" + get.Año()
                + ". kilometraje" + getKilometraje() + ", nuevo" + (isNuevo() ? "Si" : "No") + '}';
    }
    
    public static void main(String[] args) {
        Carro c = new Carro(2025, "Toyota", "Corolla");
        System.out.println(c);
        c.setKilometraje(10000.0);
        System.out.println(C);
    }
            
    
    
}
