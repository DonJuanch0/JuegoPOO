/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciopoo;

import java.util.ArrayList;

public class Casa {
    
 private String nombre;
 private ArrayList<Personaje> ejercito;

    public Casa(String nombre, ArrayList<Personaje> ejercito) {
        this.nombre = nombre;
        this.ejercito = new ArrayList<>();
     
    }

   
    public void reclutar(Personaje p) {
        if (ejercito.size() < 5 ){
            ejercito.add(p);
        } else {
            System.out.println("El ejercito de" + nombre + " ya esta full");
        }}
            
            public boolean estaVivo(){
                for (Personaje p : ejercito) {
                    if (p.estaVivo()){
                        return true;
                    }
                }
                return false;
            }
                
                public ArrayList<Personaje> obtenerGuerrerosVivos(){
                    ArrayList<Personaje> vivos = new ArrayList<>();
                    for (Personaje p : ejercito){
                        if (p.estaVivo()){
                            vivos.add(p);
                            
                        }
                    }
                    return vivos;
                }
                public void mostrarEstado(){
                    System.out.println();
                    System.out.println(" casa " + nombre + ":");
                    for (Personaje p : ejercito){
                        System.out.println(" - " + p.getNombre()+ ": " + p.getPuntosVida()+ " PV");
                    }}}
                
            
            
        
        
  