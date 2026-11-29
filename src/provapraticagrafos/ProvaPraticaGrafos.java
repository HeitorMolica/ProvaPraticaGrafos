/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package provapraticagrafos;

/**
 *
 * @author heito
 */
import java.io.IOException;

public class ProvaPraticaGrafos {

    /**
     * @param args the command line arguments
     */
    
    public static void main(String[] args) {
        System.out.println("=== PARTE 1: TESTES COM ALGORITMO DE DIJKSTRA ===\n");
        //2.a ate 2.e)
        executarTestesGrafosCompletos();
        System.out.println("\n-------------------------------------------------\n");
        // 2.f
        executarTestesCidades();
    }

    private static void executarTestesGrafosCompletos() {
        int[] tamanhosTeste = {4, 5, 6, 10, 25, 50, 100, 250, 500, 1000, 2000, 3000, 4000, 5000};
        for (int n : tamanhosTeste) {
            Grafo g = Grafo.gerarGrafoCompleto(n, 1000);
            // origem sempre sera o primeiro vertice 1 e destino sempre sera o ultimo n
            ResultadoCaminho res = g.dijkstra(1, n);
            System.out.printf("n = %-6d | comparacoes = %d%n", n, res.getComparacoes());
            }
    }

    private static void executarTestesCidades() {
        // Nomes dos arquivos e número exato de vértices informados no enunciado
        String[] arquivos = {
            "NY_Dist.txt",
            "NY_time.txt",
            "San_Francisco_Dist.txt",
            "San_Francisco_Time.txt"
        };
        int[] verticesPorArquivo = {
            264346,
            264346,
            321270,
            321270
        };

        for (int i = 0; i < arquivos.length; i++) {
            String nomeArquivo = arquivos[i];
            int totalVertices = verticesPorArquivo[i];

            try {
                Grafo grafoCidade = Leitor.lerArquivo(nomeArquivo, totalVertices);
                ResultadoCaminho resultado = grafoCidade.dijkstra(1, totalVertices);
                String distStr = null;
                if(resultado.getDistanciaDestino() == Long.MAX_VALUE){
                    distStr = "caminho impossivel";
                }
                else{
                    distStr = String.valueOf(resultado.getDistanciaDestino());
                }
    
                System.out.printf("instancia: %-24s | distancia (1 -> %d): %-12s | comparacoes: %d%n", nomeArquivo, totalVertices, distStr, resultado.getComparacoes());

            } catch (IOException e) {
                System.err.println("falha ao ler '" + nomeArquivo + e.getMessage());
            }
        }
    }
}
