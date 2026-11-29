/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provapraticagrafos;

/**
 *
 * @author heito
 */
public class Aresta {
    private int destino;
    private int peso;
    
    public Aresta(int destino, int peso){
        this.destino = destino;
        this.peso = peso;
    }
    
    public int getDestino(){
        return this.destino;
    }
    
    public int getPeso(){
        return this.peso;
    }
}
