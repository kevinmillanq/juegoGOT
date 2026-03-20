/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package got.reto;

import java.util.ArrayList;

/**
 *
 * @author Admin
 */
public class GOTReto {
    
    public static void mostrarEstado(Casa casa){
        System.out.println("---"+casa.getNombre()+"---");
        for(Personaje p : casa.obtenerGuerrerosVivos()){
            System.out.println("-"+ p.getNombre() + ": "+ p.getpuntosDeVida()+"PV");
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Casa casaStark = new Casa("Casa Stark");
        Casa casaTargarien = new Casa("Casa Targarien");
        
        casaStark.reclutarPersonaje(new Caballero("jon nieve",100,20));
        casaStark.reclutarPersonaje(new Arquero("Arya Stark",80,15));
        casaStark.reclutarPersonaje(new Caballero("Brienne",120,20));
        casaStark.reclutarPersonaje(new Curador("Maestre Luwin", 60, 0, 25));
        
        casaTargarien.reclutarPersonaje(new JineteDeDragon("Danerys",150,25));
        casaTargarien.reclutarPersonaje(new Soldado("Drogo",90,12));
        casaTargarien.reclutarPersonaje(new Soldado("Gusano Gris",90,12));
         
        System.out.println("COMIENZA LA GUERRA");
        mostrarEstado(casaStark);
        mostrarEstado(casaTargarien);
        
        int ronda= 1;
        while (casaStark.estaVivo() && casaTargarien.estaVivo()){
            System.out.println("\n--- Ronda# "+ronda+"---");
            
            for (Personaje atacante : casaStark.obtenerGuerrerosVivos()) {
        if (!casaTargarien.estaVivo()) break;
        if (atacante instanceof Curador) {

    ArrayList<Personaje> aliados = casaStark.obtenerGuerrerosVivos();
    Personaje aliado = aliados.get((int)(Math.random() * aliados.size()));
    ((Curador) atacante).curar(aliado);

 } else {
    ArrayList<Personaje> enemigos = casaTargarien.obtenerGuerrerosVivos();
    Personaje objetivo = enemigos.get((int)(Math.random() * enemigos.size()));
    int daño = atacante.atacar();
    objetivo.setpuntosDeVida(objetivo.getpuntosDeVida() - daño);
    if (objetivo.getpuntosDeVida() < 0) objetivo.setpuntosDeVida(0);
    System.out.println("[Stark] " + atacante.getNombre() + " ataca a " + objetivo.getNombre() + ": -" + daño + " PV");
  }
      }
            for (Personaje atacante : casaTargarien.obtenerGuerrerosVivos()) {
        if (!casaStark.estaVivo()) break;
        ArrayList<Personaje> enemigos = casaStark.obtenerGuerrerosVivos();
        Personaje objetivo = enemigos.get((int)(Math.random() * enemigos.size()));
        int daño = atacante.atacar();
        objetivo.setpuntosDeVida(objetivo.getpuntosDeVida() - daño);
        if (objetivo.getpuntosDeVida() < 0) objetivo.setpuntosDeVida(0);
        System.out.println("[Targaryen] " + atacante.getNombre() + " ataca a " + objetivo.getNombre() + ": -" + daño + " PV");
      }
        System.out.println("\n--- Estado tras ronda #" + ronda + " ---");
        mostrarEstado(casaStark);
        mostrarEstado(casaTargarien);
        ronda++;
        }
        String ganador = casaStark.estaVivo() ? casaStark.getNombre() : casaTargarien.getNombre();
        System.out.println("\n=== GANADOR: " + ganador + " ===");
    }
}