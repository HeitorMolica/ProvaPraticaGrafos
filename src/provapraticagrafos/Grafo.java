/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provapraticagrafos;

/**
 *
 * @author heito
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Random;

public class Grafo {
    private int numVertices;
    private List<Aresta>[] adjacencias;

    public Grafo(int numVertices) {
        this.numVertices = numVertices;
        
        this.adjacencias = new ArrayList[numVertices + 1];//comeca no 1 e termina no N
        for (int i = 1; i <= numVertices; i++) {
            this.adjacencias[i] = new ArrayList<>();
        }
    }

    public void adicionarAresta(int origem, int destino, int peso) {
        //evitar arestas invalidas
        if (origem >= 1 && origem <= numVertices && destino >= 1 && destino <= numVertices) {
            adjacencias[origem].add(new Aresta(destino, peso));
        }
    }

    public int getNumVertices() {
        return numVertices;
    }

    //gera grafo direcionado com pesos aleatorios
    public static Grafo gerarGrafoCompleto(int n, int pesoMaximo) {
        Grafo grafo = new Grafo(n);
        Random random = new Random();

        for (int u = 1; u <= n; u++) {
            for (int v = 1; v <= n; v++) {
                if (u != v) { // nao pode ter loops
                    int peso = random.nextInt(pesoMaximo) + 1; // peso sempre tem que ser maior que 0
                    grafo.adicionarAresta(u, v, peso);
                }
            }
        }
        return grafo;
    }

    //item 2.I
    public ResultadoCaminho dijkstra(int origem, int destinoAlvo) {
        long[] dist = new long[numVertices + 1];
        boolean[] visitado = new boolean[numVertices + 1];
        Arrays.fill(dist, Long.MAX_VALUE);

        // contador
        long[] comparacoes = new long[]{0};

        // classe interna para o Min-Heap
        class No implements Comparable<No> {
            final int vertice;
            final long distancia;

            No(int vertice, long distancia) {
                this.vertice = vertice;
                this.distancia = distancia;
            }

            @Override
            public int compareTo(No outro) {
                comparacoes[0]++; // conta comparacoes dentro do heap
                return Long.compare(this.distancia, outro.distancia);
            }
        }

        dist[origem] = 0;
        PriorityQueue<No> pq = new PriorityQueue<>();
        pq.add(new No(origem, 0));

        while (!pq.isEmpty()) {
            No atual = pq.poll();
            int u = atual.vertice;

            // descarta entradas inutilizadas da fila 
            if (visitado[u]) {
                continue;
            }
            visitado[u] = true;

            for (Aresta aresta : adjacencias[u]) {
                int v = aresta.getDestino();
                if (!visitado[v]) {
                    long novaDist = dist[u] + aresta.getPeso();
                    comparacoes[0]++; // conta comparacoes do relaxamento
                    if (novaDist < dist[v]) {
                        dist[v] = novaDist;
                        pq.add(new No(v, novaDist));
                    }
                }
            }
        }

        return new ResultadoCaminho(dist[destinoAlvo], comparacoes[0]);
    }
    
    // item 3.I - Heuristica Gulosa (vizinho mais proximo sem backtracking)
    public ResultadoCaminho heuristicaGulosa(int origem, int destinoAlvo) {
        long[] dist = new long[numVertices + 1];
        boolean[] visitado = new boolean[numVertices + 1];
        Arrays.fill(dist, Long.MAX_VALUE);

        long comparacoes = 0;
        int atual = origem;
        dist[origem] = 0;

        while (atual != -1 && atual != destinoAlvo) {
            visitado[atual] = true;

            int proximoVertice = -1;
            int menorPeso = Integer.MAX_VALUE;

            // avalia apenas os vizinhos imediatos nao visitados do vertice atual
            for (Aresta aresta : adjacencias[atual]) {
                int v = aresta.getDestino();
                if (!visitado[v]) {
                    comparacoes++; // conta comparacao de peso para escolher a menor aresta
                    if (aresta.getPeso() < menorPeso) {
                        menorPeso = aresta.getPeso();
                        proximoVertice = v;
                    }
                }
            }

            // se encontrou vizinho valido, avanca e acumula a distancia
            if (proximoVertice != -1) {
                dist[proximoVertice] = dist[atual] + menorPeso;
            }

            atual = proximoVertice;
        }

        // se chegou ao destinoAlvo, dist[destinoAlvo] tera a soma; caso contrario, Long.MAX_VALUE
        return new ResultadoCaminho(dist[destinoAlvo], comparacoes);
    }
}

