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
        System.out.println("=== TESTES EM GRAFOS COMPLETOS (DIJKSTRA VS HEURISTICA GULOSA) ===\n");
        // Itens 2.II (a-e) e 3.II (a-e)
        executarTestesGrafosCompletos();
        
        System.out.println("\n-----------------------------------------------------------------\n");
        
        System.out.println("=== TESTES EM INSTANCIAS REAIS (DIJKSTRA VS HEURISTICA GULOSA) ===\n");
        // Itens 2.II (f) e 3.II (f)
        executarTestesCidades();
    }

    private static void executarTestesGrafosCompletos() {
        int[] tamanhosTeste = {4, 5, 6, 10, 25, 50, 100, 250, 500, 1000, 2000, 3000, 4000, 5000};
        for (int n : tamanhosTeste) {
            Grafo g = Grafo.gerarGrafoCompleto(n, 1000);
            // origem sempre sera o primeiro vertice 1 e destino sempre sera o ultimo n
            ResultadoCaminho resDijkstra = g.dijkstra(1, n);
            ResultadoCaminho resGuloso = g.heuristicaGulosa(1, n);
            
            System.out.printf("n = %-6d | Dijkstra = %-10d | Guloso = %d%n", 
                n, resDijkstra.getComparacoes(), resGuloso.getComparacoes());   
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
                
                // Executa Dijkstra (Item 2.II.f)
                ResultadoCaminho resDijkstra = grafoCidade.dijkstra(1, totalVertices);
                String distDijkstraStr = (resDijkstra.getDistanciaDestino() == Long.MAX_VALUE) 
                        ? "caminho impossivel" 
                        : String.valueOf(resDijkstra.getDistanciaDestino());

                // Executa Heuristica Gulosa no mesmo grafo (Item 3.II.f)
                ResultadoCaminho resGuloso = grafoCidade.heuristicaGulosa(1, totalVertices);
                String distGulosoStr = (resGuloso.getDistanciaDestino() == Long.MAX_VALUE) 
                        ? "caminho impossivel" 
                        : String.valueOf(resGuloso.getDistanciaDestino());
    
                System.out.printf("Instancia: %s (1 -> %d)%n", nomeArquivo, totalVertices);
                System.out.printf("  [Dijkstra] Distancia: %-18s | Comparacoes: %d%n", 
                        distDijkstraStr, resDijkstra.getComparacoes());
                System.out.printf("  [Guloso]   Distancia: %-18s | Comparacoes: %d%n%n", 
                        distGulosoStr, resGuloso.getComparacoes());
                
            } catch (IOException e) {
                System.err.println("falha ao ler '" + nomeArquivo + e.getMessage());
            }
        }
    }
}
