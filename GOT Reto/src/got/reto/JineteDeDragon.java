/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package got.reto;

/**
 *
 * @author Admin
 */
public class JineteDeDragon extends Personaje{
    public JineteDeDragon(String nombre, int PuntosDeVida, int NivelDeAtaque) {
        super(nombre, PuntosDeVida, NivelDeAtaque);
    }
    @Override
    public int atacar(){
        int azar = (int)(Math.random()*100)+1;
        int dañoAzar;
        if (azar<=30){
            dañoAzar=0;
            System.out.println("El jinete de dragon fallo el ataque (daño 0)");
        }else{
            dañoAzar = getnivelDeAtaque() *3;
            System.out.println("daño masivo");
        }
        return dañoAzar; 
    }
}
