/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package got.reto;

/**
 *
 * @author Admin
 */
public abstract class Personaje {
    private String nombre;
    private int puntosDeVida;
    private int nivelDeAtaque;

    public Personaje(String nombre, int puntosDeVida, int nivelDeAtaque) {
        this.nombre = nombre;
        this.puntosDeVida = puntosDeVida;
        this.nivelDeAtaque = nivelDeAtaque;
    }
    public abstract int atacar();
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getpuntosDeVida() {
        return puntosDeVida;
    }

    public void setpuntosDeVida(int PuntosDeVida) {
        this.puntosDeVida = PuntosDeVida;
    }

    public int getnivelDeAtaque() {
        return nivelDeAtaque;
    }

    public void setnivelDeAtaque(int NivelDeAtaque) {
        this.nivelDeAtaque = NivelDeAtaque;
    }   
}
