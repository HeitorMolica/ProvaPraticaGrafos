/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provapraticagrafos;

/**
 *
 * @author heito
 */

//classe para faciliar fazer os graficos
public class ResultadoCaminho {
    private long distanciaDestino;
    private long comparacoes;
    
    //apenas armazena os dados
    public ResultadoCaminho(long distanciaDestino, long comparacoes) {
        this.distanciaDestino = distanciaDestino;
        this.comparacoes = comparacoes;
    }

    public long getDistanciaDestino() {
        return distanciaDestino;
    }

    public long getComparacoes() {
        return comparacoes;
    }
}