/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package got.reto;

/**
 *
 * @author Admin
 */
public class Soldado extends Personaje{
        public Soldado(String nombre, int PuntosDeVida, int nivelDeAtaque) {
        super(nombre, PuntosDeVida, nivelDeAtaque);
}
        @Override 
        public int atacar(){
        int aleatorio =(int)(Math.random()* 5)+1;
        int ataqueNormal = getnivelDeAtaque() + aleatorio;
        return ataqueNormal;
        }
}