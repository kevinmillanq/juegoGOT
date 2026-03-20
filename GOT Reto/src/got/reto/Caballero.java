/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package got.reto;

/**
 *
 * @author Admin
 */
public class Caballero extends Personaje{

    public Caballero(String nombre, int PuntosDeVida, int nivelDeAtaque) {
        super(nombre, PuntosDeVida, nivelDeAtaque);
    }
    @Override
    public int atacar(){
        int probabilidad = (int)(Math.random()*100)+1;
        int dañoFinal;
        if(probabilidad<=25){
            dañoFinal =(getnivelDeAtaque() * 2)+5;
            System.out.println("Golper Critico");
        }else{
            dañoFinal = getnivelDeAtaque() + 3;
            System.out.println("Ataque normal");
        }
        return dañoFinal;
    }
}