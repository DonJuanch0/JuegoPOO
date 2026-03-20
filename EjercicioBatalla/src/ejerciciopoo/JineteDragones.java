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
public class JineteDragones extends Personaje{

    public JineteDragones(String nombre, int puntosVida, int nivelAtk) {
        super(nombre, puntosVida, nivelAtk);
    }
    private Random random = new Random();
    
    @Override
    
    public int atacar(){
        int probabilidad = random.nextInt(100);
        if (probabilidad < 30){
            System.out.println(getNombre() + " ataca con dragon y falla el ataque ");
            return 0;
        } else {
    int daño = getNivelAtk() * 3;
        System.out.println(getNombre() +" ataca con dragon y hace " + daño + " de daño");
        return daño;
        }
    }
    
}
