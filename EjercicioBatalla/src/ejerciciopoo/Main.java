/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejerciciopoo;

import java.util.Random;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
      


        Casa stark = new Casa("Stark ", new ArrayList());
        
        stark.reclutar(new Caballero("Jon Nieve ", 100, 15));
        stark.reclutar(new Arquero("Arya Stark ", 80, 12));
        stark.reclutar(new Soldado("Torrhen ", 90, 10));

        System.out.println();

        Casa targaryen = new Casa("Targaryen", new ArrayList());
        targaryen.reclutar(new JineteDragones("Daenerys", 150, 18));
        targaryen.reclutar(new Soldado("Drogo", 90, 13));
        targaryen.reclutar(new Arquero("Missandei", 75, 10));

        System.out.println("COMIENZA LA GUERRA POR EL TRONO DE HIERRO");
        
        
        System.out.println("Casa Stark vs Casa Targaryen");
       

        mostrarEstado(stark, targaryen);

        Random random = new Random();
        int ronda = 1;

        while (stark.estaVivo() && targaryen.estaVivo()) {
            System.out.println();

            System.out.println("========= Ronda " + ronda + " ===========");
           

            for (Personaje atacante : stark.obtenerGuerrerosVivos()) {
                if (!targaryen.estaVivo())
                    break;
                Personaje objetivo = targaryen.obtenerGuerrerosVivos().get(random.nextInt(targaryen.obtenerGuerrerosVivos().size()));
                int daño = atacante.atacar();
                objetivo.setPuntosVida(objetivo.getPuntosVida() - daño);
                System.out.println(""+ objetivo.getNombre() + " queda con " + objetivo.getPuntosVida() + " PV.");
                System.out.println();
                if (!objetivo.estaVivo()) {
                    System.out.println();
                    System.out.println(objetivo.getNombre() + " ________ha caido_______ ");
                }
            }

            for (Personaje atacante : targaryen.obtenerGuerrerosVivos()) {
                if (!stark.estaVivo()) break;
                Personaje objetivo = stark.obtenerGuerrerosVivos().get(random.nextInt(stark.obtenerGuerrerosVivos().size()));
                int daño = atacante.atacar();
                objetivo.setPuntosVida(objetivo.getPuntosVida() - daño);
                System.out.println("  -> " + objetivo.getNombre() + " queda con " + objetivo.getPuntosVida() + " PV.");
                System.out.println();
                if (!objetivo.estaVivo()) {
                    System.out.println();
                    System.out.println(objetivo.getNombre() + " _______ha caido______");
                }
            }
     

            mostrarEstado(stark, targaryen);
            ronda++;
        }

        System.out.println();
        System.out.println("FIN DE LA GUERRA");
        if (stark.estaVivo()) {
            System.out.println("La Casa STARK gana el Trono de Hierro");
        } else {
            System.out.println();
            System.out.println("La Casa TARGARYEN gana el Trono de Hierro");
        }
    }

    public static void mostrarEstado(Casa casa1, Casa casa2) {
        System.out.println();
        System.out.println("Estado de los Ejercitos");
        System.out.println();
        casa1.mostrarEstado();
        casa2.mostrarEstado();
       
    }
}
    


