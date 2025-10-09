/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo;

<<<<<<< HEAD

import java.time.Year;
import java.util.ArrayList;
import java.util.Iterator;

public class Carretera {

    private String nombre;
    private ArrayList<Carro> carros;

    public Carretera(String nombre) {
        this.nombre = nombre;
        this.carros = new ArrayList<>();
    }

    public void agregarCarro(Carro carro) {
        if (carro != null) {
            this.carros.add(carro);
            this.verificarEstado();
        }
    }

    public int cantidadDeCarros() {
        return this.carros.size();
    }

    public void verificarEstado() {
        int cantidad = cantidadDeCarros();
        int rango;
        if (cantidad <= 2) {
            rango = 1;
        } else if (cantidad <= 4) {
            rango = 2;
        } else if (cantidad <= 6) {
            rango = 3;
        } else if (cantidad <= 8) {
            rango = 4;
        } else {
            rango = 5;
        }
        switch (rango) {
            case 1 -> System.out.printf("La carretera %s tiene un flujo ligero.%n", this.nombre);
            case 2 -> System.out.printf("La carretera %s tiene un flujo moderado.%n", this.nombre);
            case 3 -> System.out.printf("La carretera %s está comenzando a congestionarse.%n", this.nombre);
            case 4 -> System.out.printf("Se está generando un embotellamiento en la carretera %s.%n", this.nombre);
            default -> System.out.println("La carretera está colapsada, hay mucho embotellamiento.");
        }
    }

    public void listarCarros() {
        Iterator<Carro> it = this.carros.iterator();
        if (!it.hasNext()) {
            System.out.println("No hay carros en la carretera " + this.nombre + ".");
        }
        while (it.hasNext()) {
            Carro next = it.next();
            System.out.printf(" %s[%s]%n", next.getMarca(), next.getModelo());
        }
    }

    public void removerCarrosAntiguos() {
        int actual = Year.now().getValue();
        int removidos = 0;
        Iterator<Carro> it = this.carros.iterator();
        while (it.hasNext()) {
            Carro next = it.next();
            if ((actual - next.getAño()) > 20) {
                it.remove();
                removidos++;
            }
        }
        if (removidos > 0) {
            System.out.printf("Se removieron %d carros antiguos de la carretera %s.%n", removidos, this.nombre);
        } else {
            System.out.printf("No hay carros con más de 20 años en la carretera %s.%n", this.nombre);
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Carretera " + nombre + " (" + cantidadDeCarros() + " carros):\n");
        for (Carro c : carros) {
            sb.append("  ").append(c.toString()).append("\n");
        }
        return sb.toString();
    }
}
=======
/**
 *
 * @author carlo
 */
public class Carretera {
    
}
>>>>>>> b327889ca3cc21bcc8dc5c5becf0bda6c04d0d0f
