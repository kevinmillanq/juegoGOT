/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package got.reto;

/**
 *
 * @author Admin
 */
public class Curador extends Personaje{

  private int cantidadCura;

  public Curador(String nombre, int puntosDeVida, int nivelDeAtaque, int cantidadCura) {
    super(nombre, puntosDeVida, nivelDeAtaque);
    this.cantidadCura = cantidadCura;
  }

  @Override
  public int atacar() {
    return 0;
  } 

  public void curar(Personaje aliado) {
    int vidaActual = aliado.getpuntosDeVida();
    aliado.setpuntosDeVida(vidaActual + cantidadCura);
    System.out.println("[CURA] " + getNombre() + " cura a " + aliado.getNombre() + " +" + cantidadCura + " PV");
  }

  public int getCantidadCura() { 
    return cantidadCura; }
}   