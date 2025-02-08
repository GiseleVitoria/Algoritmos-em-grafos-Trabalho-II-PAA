package ClassesDoPrograma;

import java.awt.Menu;


import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		System.out.println("\n---- Trabalho II - PAA (GRAFOS) ----\n");	
		MenuPrincipal();
	}
	
	/* Menu principal.
	Entrada: Nenhuma.
	Retorno: Nenhum retorno. 
	Pré-condição: Nenhuma.
	Pós-condição: Nenhuma.
	*/	
	public static void MenuPrincipal() {
		
		int carregarArq = 8;
			
		while(carregarArq == 8) {
			
			Grafo g = null;
			Scanner lerTeclado = new Scanner(System.in);
			String arquivo = null;
			int vOrigem = 0;
			int op = 0;

			while(g == null) {
				System.out.println("-- Carregar Grafo\n\n> Entre com o nome do arquivo:");
				arquivo = lerTeclado.nextLine();
				System.out.println("\nArquivo: " + arquivo + "\n");
				
				try {
					g = new Grafo(arquivo);
				} catch (IOException e) {
					System.out.println("Arquivo invalido. Tente novamente.\n ");
					}
				}
						
				// Menu 
				do {
					System.out.print("\n--- MENU PRINCIPAL ---\n\n");
					System.out.print("[1] Desenhar Grafo\n");
					System.out.print("[2] Busca em Profundidade\n");
					System.out.print("[3] Busca em Largura\n");
					System.out.print("[4] Bellman-Ford\n");
					System.out.print("[5] Kruskal\n");
					System.out.print("[6] Componentes Conexas\n");
					System.out.print("[7] Componentes Fortemente Conexas\n");
					System.out.print("[8] Carregar Outro Grafo\n");
					System.out.print("[9] Sair\n");
					op = lerTeclado.nextInt();
					
					switch(op) {
					case 1:
						System.out.print("[1] Desenhar Grafo\n");
						try {
							String nomeGrafo = arquivo.substring(0, arquivo.indexOf('.'));
							g.criaGrafo(nomeGrafo);
							System.out.println("\nGrafo desenhado com sucesso.\nVeja a imagem na pasta grafos desenhados.");
						} catch (Exception e) {
							 System.out.println("Erro ao desenhar grafo: " + e.getMessage());
						}
						break;
					case 2:
						System.out.print("\n[2] Busca em Profundidade\n\nVertice de origem: ");
						vOrigem = 0;
						vOrigem = lerTeclado.nextInt();
						
						List<Integer> dir = g.BuscaProfundidade_DFS(vOrigem);
						
						System.out.print("\n[ ");
						for (Integer i : dir) 
							System.out.print(i + " ");
						
						System.out.print("]\n");
						break;
					case 3:
						System.out.print("[3] Busca em Largura\n\nVertice de origem: ");
						vOrigem = lerTeclado.nextInt();
						dir = g.BuscaPorLargura_BFS(vOrigem);
						
						System.out.print("\n[ ");
						for (Integer integer : dir) 
							System.out.print(integer + " ");
						
						System.out.print("]\n");
						break;
					case 4:
						System.out.print("[4] Bellman-Ford\n\nSomente grafo orientado.\n");
						/*dado um vertice de origem de um grafo orientado, calcular os menores caminhos para os demais vertices*/
						
						if(!g.ehGrafoOrientado()) {
							System.out.print("O grafo carregado nao e orientado.\n");
						}else {
							System.out.print("\nVertice origem: \n");
							vOrigem = lerTeclado.nextInt();
							
							if(g.BellmanFord(vOrigem)) 
								System.out.println("\nFim.");
							else 
								System.out.println("\nContem ciclo de peso negativo.\nSe o grafo tiver um ciclo de peso negativo, o algoritmo indica que não existe solução. ");
							
						}
						
						break;
					case 5:
						System.out.print("[5] Kruskal\n\nSomente aceita grafos nao orientados.\n");
						/*Kruskal busca formar uma árvore geradora mínima (MST), que conecta todos os vértices do grafo com o menor custo possível. Como árvores geradoras mínimas só fazem sentido em grafos não orientados, Kruskal não é adequado para grafos orientados.*/
						
						if(g.ehGrafoOrientado()) {
							System.out.print("\nEsse grafos e orientado. Nao aceito.\n");
						} else {
							
							ConjuntoDeElementos<Aresta> c = g.Kruskall();
							List<Aresta> listaArestas = c.getElementos();
							
							int peso = 0;
							
							// calcula o total do peso
							for (Aresta a : listaArestas) 
								peso += a.getPeso();
							
							System.out.println("Peso final total = " + peso);
							
							System.out.print("Arestas encontradas	[ ");
							c.ImprimeConjunto();
							System.out.print(" ]\n");
							
							String novoArquivo = arquivo.substring(0, arquivo.indexOf('.')) + "_Kruskal"; // cria nome do arquivo img gerado
							g.criaGrafo(novoArquivo, listaArestas);
						}
						break;
		
					case 6:
						System.out.print("[6] Componentes Conexas\nSomente aceita grafos nao orientados.\n");
						
						if(g.ehGrafoOrientado()) {
							System.out.print("\nEsse grafos e orientado. Nao aceito.\n");
						} else {
							
							List<List<Integer>> componentes = g.componentesConexas();
							
							System.out.print("\nOrdem decrescente de tamanho: \n");
							g.ExibirComponentesConexas(componentes);
							//DesenharGrafoCC(componentes);
							
							System.out.print("\n\nOrdem crescente de tamanho: \n");
							g.ExibirComponentesConexasCrescente(componentes);
						
						}
						
						break;
					case 7: 
						System.out.print("[7] Componentes Fortemente Conexas\n\n");
						
						if(g.ehGrafoOrientado()) {
							
							try {
								String nomeGrafo = arquivo.substring(0, arquivo.indexOf('.')) + "_Componente_fortemente_conexas";
						        // Encontrar e imprimir as componentes fortemente conexas
						        g.EncontrarCFCs(nomeGrafo);
								//desenhaGrafoCFC(arquivo,g);
						        
						        System.out.println("\nGrafo desenhado com sucesso.\nVeja a imagem na pasta grafos desenhados.");

							} catch (Exception e) {
								System.out.println("Erro ao desenhar grafo: " + e.getMessage());
							}
							
						} else {
							System.out.print("\nComponentes conexas somente aceita Grafos orientados.\n");
						}
						
		                break;
		                
					case 8: // Carregar outro arquivo txt
						carregarArq = 8;
						op = 9;
		                break;
		                
					case 9://Sair
						System.out.println("Saindo.....");
						lerTeclado.close();
						carregarArq = -1;
						break;
						
					default: 
						System.out.print("Opcao incorreta. Tente novamente.\n");
		
					}
				} while(op != 9);
				
			}
			
	 }
	
}
