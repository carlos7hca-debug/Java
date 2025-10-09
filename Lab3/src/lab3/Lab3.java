/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab3;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
<<<<<<< HEAD
import poo.Carretera;
=======
>>>>>>> b327889ca3cc21bcc8dc5c5becf0bda6c04d0d0f
import poo.Carro;
import poo.Garaje;

/**
 *
 * @author carlo
 */
public class Lab3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        
        Carro c1 = new Carro();
        c1.setMarca("Toyota");
        c1.setModelo("Yaris");
        c1.setColor("Verde");
        System.out.println(c1.toString());
        
        Carro c2 = new Carro("Ford","Bronco", "Negro", 2024);
<<<<<<< HEAD
        Carro c3 = new Carro("Honda","Civic", "Rojo", 2000);
        Carro c4 = new Carro("Nissan","Sentra", "Azul", 1995);
        Carro c5 = new Carro("Hyundai","Accent", "Blanco", 2018);
        Carro c6 = new Carro("Chevrolet","Aveo", "Gris", 2010);
        Carro c7 = new Carro("Kia","Sportage", "Negro", 2021);
        Carro c8 = new Carro("Mazda","3", "Rojo", 2002);
        Carro c9 = new Carro("Suzuki","Swift", "Blanco", 1998);
        Carro c10 = new Carro("BMW","X5", "Azul", 2024);
        System.out.println(c2.toString());
        
        Carretera ruta1 = new Carretera("Ruta 27");
        Carretera ruta2 = new Carretera("Cicunvalacion");
        Carretera ruta3 = new Carretera("Interamericana");

        ruta1.agregarCarro(c1);
        ruta2.agregarCarro(c2);
        ruta2.agregarCarro(c3);
        ruta2.agregarCarro(c4);
        ruta2.agregarCarro(c5);
        ruta3.agregarCarro(c6);
        ruta3.agregarCarro(c7);
        ruta3.agregarCarro(c8);
        ruta3.agregarCarro(c9);
        ruta3.agregarCarro(c10);
        
        Garaje miGaraje = new Garaje(10);
        miGaraje.aparcarCarro(c1);
        miGaraje.aparcarCarro(c2);
        miGaraje.aparcarCarro(c3);
=======
        System.out.println(c2.toString());
        
        Garaje miGaraje = new Garaje(2);
        miGaraje.aparcarCarro(c1);
        miGaraje.aparcarCarro(c2);
        miGaraje.aparcarCarro(c1);
>>>>>>> b327889ca3cc21bcc8dc5c5becf0bda6c04d0d0f
    }
    
}
