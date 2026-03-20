/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciopoo;

import java.util.Random;

/**
 *
 * @author PROFESIONAL19.27
 */
public class Soldado extends Personaje{

    public Soldado(String nombre, int puntosVida, int nivelAtk) {
        super(nombre, puntosVida, nivelAtk);
    }
    private Random random = new Random();
    
    @Override
    public int atacar (){
        int daño =getNivelAtk() + (random.nextInt(5) + 1);
        System.out.println(getNombre() + " Ataca con espada y hace " + daño + " de daño");
        return daño;
    }
    
}
