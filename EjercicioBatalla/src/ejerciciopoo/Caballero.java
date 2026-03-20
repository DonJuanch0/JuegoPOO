/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciopoo;

import java.util.Random;
public class Caballero extends Personaje {

    public Caballero(String nombre, int puntosVida, int nivelAtk) {
        super(nombre, puntosVida, nivelAtk);
    }
    private Random random = new Random();

    @Override
    
    public int atacar(){
        
        int probabilidad = random.nextInt(100);
        int daño;
        
        if (probabilidad < 25 ){
            daño = getNivelAtk() * 2 + 5;
            
             System.out.println(getNombre() +  "  ataca con ESPADA. GOLPE CRITICO Hace " + daño + " de daño ");
        }
        else {
            daño = getNivelAtk() + 3;
            System.out.println(getNombre() +  "  ataca con ESPADA y hace" + daño + " de daño ");
        }
        return daño;
    }}

    