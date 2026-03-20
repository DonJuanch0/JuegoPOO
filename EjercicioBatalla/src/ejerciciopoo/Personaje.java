/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciopoo;

/**
 *
 * @author PROFESIONAL19.27
 */
public abstract class Personaje {
     private String nombre;
     private int puntosVida;
     private int nivelAtk;

    public Personaje(String nombre, int puntosVida, int nivelAtk) {
        this.nombre = nombre;
        this.puntosVida = puntosVida;
        this.nivelAtk = nivelAtk;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPuntosVida() {
        return puntosVida;
    }

   
      public void setPuntosVida(int puntosVida) {
    this.puntosVida = Math.max(0, puntosVida);

    }

    public int getNivelAtk() {
        return nivelAtk;
    }

    public void setNivelAtk(int nivelAtk) {
        this.nivelAtk = nivelAtk;
        
    }
    
     public abstract int atacar();

    boolean estaVivo(){
        return puntosVida > 0;
    }
        
}

