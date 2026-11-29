/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provapraticagrafos;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.StringTokenizer;

/**
 *
 * @author heito
 */
public class Leitor {
    //le o arquivo e ignora linhas que comecao com c
    public static Grafo lerArquivo(String caminhoArquivo, int numVerticesInformado) throws IOException {
        Grafo grafo = new Grafo(numVerticesInformado);

        try (BufferedReader br = new BufferedReader(new FileReader(caminhoArquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                linha = linha.trim();
                
                // ignora linhas ate encontrar linhas de aresta ('a ')
                if (linha.isEmpty() || !linha.startsWith("a ")) {
                    continue;
                }

                StringTokenizer st = new StringTokenizer(linha);
                st.nextToken(); // consome o 'a'
                int origem = Integer.parseInt(st.nextToken());
                int destino = Integer.parseInt(st.nextToken());
                int peso = Integer.parseInt(st.nextToken());

                grafo.adicionarAresta(origem, destino, peso);
            }
        }
        return grafo;
    }  
}
