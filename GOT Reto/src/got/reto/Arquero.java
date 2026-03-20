/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package got.reto;

/**
 *
 * @author Admin
 */
public class Arquero extends Personaje{

    public Arquero(String nombre, int PuntosDeVida, int NivelDeAtaque) {
        super(nombre, PuntosDeVida, NivelDeAtaque);
    }
    @Override
    public int atacar(){
        int aleatorio =(int)(Math.random()*8)+1;
        int daño = getnivelDeAtaque() + aleatorio;
        return daño;
    }
}
