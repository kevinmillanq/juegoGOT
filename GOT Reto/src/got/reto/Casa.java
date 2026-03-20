/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package got.reto;
import java.util.ArrayList;

/**
 *
 * @author Admin
 */
public class Casa {
    private String nombre;
    private ArrayList <Personaje> ejercito;

    public Casa(String nombre) {
        this.nombre = nombre;
        this.ejercito = new ArrayList<>();
    }
    public void reclutarPersonaje(Personaje p){
    ejercito.add(p);
    }
    public boolean estaVivo(){
        for(Personaje p: ejercito){
            if(p.getpuntosDeVida()>0){
                return true;
            }
        }
        return false;
    }
 
    public ArrayList<Personaje>obtenerGuerrerosVivos(){
        ArrayList<Personaje>vivos=new ArrayList<>();
        for (Personaje p: ejercito){
            if(p.getpuntosDeVida()>0){
                vivos.add(p);
            }
        }
        return vivos;
    }
    public String getNombre(){
        return nombre;
    }
    public ArrayList<Personaje>getEjercito(){
        return ejercito;
    }
}