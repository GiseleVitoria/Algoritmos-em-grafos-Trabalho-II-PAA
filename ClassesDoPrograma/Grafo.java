package ClassesDoPrograma;


import java.io.BufferedReader;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Random;
import java.util.Set;
import java.util.Stack;

import static guru.nidi.graphviz.model.Factory.mutGraph;
import static guru.nidi.graphviz.model.Factory.mutNode;
import guru.nidi.graphviz.attribute.Color;
import guru.nidi.graphviz.attribute.Label;
import guru.nidi.graphviz.attribute.Style;
import guru.nidi.graphviz.engine.Format;
import guru.nidi.graphviz.engine.Graphviz;
import guru.nidi.graphviz.model.Link;
import guru.nidi.graphviz.model.MutableGraph;


enum Cores_grafo {branco,cinza,preto};

public class Grafo {
	
	// Variaveis do grafo
	private boolean grafo_Orientado;
	private Integer vertice;
	private List<VizinhoAdj>[] lista_vet_adjacentes;

	// Variaveis do DFS E BFS
	private Cores_grafo cor[];
	private Integer d[];
	private Integer pi[] ;
	private Integer f[];
	private Integer timestamp = 0;

	/* Construtor 
	   Entrada: Nenhuma.
	   Retorno: Nenhum.
	   Pré-condição: Nenhum.
	   Pós-condição: Nenhuma.
	*/
	public Grafo(Integer vertice, boolean orientado) {
		this.vertice = vertice;
		this.grafo_Orientado = orientado;
	}


	/* Construtor
	   Entrada: nome do Arquivo.
	   Retorno: Nenhum.
	   Pré-condição: string com nome do arquivo.
	   Pós-condição: mensagem se encontrou ou não o arquivo.
	*/
	public Grafo(String nomeArquivo) throws IOException {
		
		BufferedReader buffRead = new BufferedReader(new InputStreamReader(new FileInputStream(nomeArquivo), "UTF-8"));
		int lerVertice =  buffRead.read();
		char c = (char) lerVertice;
		while(c != '=' ) { // encontra a quantidade de vertice
			lerVertice =  buffRead.read();
			c = (char) lerVertice;
		}
		
		this.grafo_Orientado = buffRead.readLine().equalsIgnoreCase("sim");
		
		lerVertice =  buffRead.read();
		c = (char) lerVertice;
		
		while(c != '=' ) {
			lerVertice =  buffRead.read();
			c = (char) lerVertice;
		}
		
		this.vertice = Integer.parseInt(buffRead.readLine());
		this.lista_vet_adjacentes = new ArrayList[this.vertice];
		
		for(int i = 0; i < this.vertice; i++) {
			this.lista_vet_adjacentes[i] = new ArrayList<VizinhoAdj>();
		}
		
		int v1 = 0;
		int v2 = 0;
		int peso = 0;
		while(lerVertice != -1) {
			while(lerVertice != -1) {
			    // Le '('
			    while(c != '(') {
			        lerVertice =  buffRead.read();
			        c = (char) lerVertice;
			    }

			    // Le primeiro vertice v
			    StringBuilder vStr = new StringBuilder();
			    lerVertice = buffRead.read();
			    c = (char) lerVertice;
			    while(c != ',' && c != ')') {  // Agora inclui ')' no loop
			    	// add cada caractere na str
			        vStr.append(c);  
			        lerVertice = buffRead.read();
			        c = (char) lerVertice;
			    }
	
			    if (c == ')') { // Se encontrou ) antes de , (1) break
			        break; 
			    }

			    v1 = Integer.parseInt(vStr.toString()); 

			    // Procura , antes de ler o proximo caracter 
			    while(c != ',') {
			        lerVertice =  buffRead.read();
			        c = (char) lerVertice;
			    }

			    // Le o vertice w
			    StringBuilder wStr = new StringBuilder();
			    lerVertice = buffRead.read();
			    c = (char) lerVertice;
			    while(c != ':' && c != ')') { //  inclui ) no loop
			        wStr.append(c); 
			        lerVertice = buffRead.read();
			        c = (char) lerVertice;
			    }
			    
			    v2 = Integer.parseInt(wStr.toString()); 

			    // Procura :
			    while(c != ':') {
			        lerVertice =  buffRead.read();
			        c = (char) lerVertice;
			    }

			    // Le peso
			    String pesoStr = buffRead.readLine().trim(); // le peso e exclui espaços extras			    
			    peso = Integer.parseInt(pesoStr); 
			   			    
			    System.out.println("Aresta: (" + v1 + "," + v2 + "): " + peso);

			    insereAresta(new Aresta(v1, v2, peso));
			    
			    // ler caracter proximo
			    lerVertice = buffRead.read();
			    c = (char) lerVertice;
			}
		}

		buffRead.close();
	}


	/* Retorna a quantidade de vertices no grafo.
	   Entrada: Nenhuma.
	   Retorno: quantidade de vertices.
	   Pré-condição: Nenhuma.
	   Pós-condição: retorna o valor da quantidade.
	*/
	public Integer getVertice() {
		return vertice;
	}

	/* Verifica se o grafo e orientado.
	   Entrada: Nenhuma.
	   Retorno: variavel boolean, verdadeiro ou falso.
	   Pre-condicao: Nenhuma.
	   Pos-condicao: Retorna true se o grafo for orientado, caso contrario, false.
	*/
	public boolean ehGrafoOrientado() {
		return grafo_Orientado;
	}

	/* Insere uma aresta.
	   Entrada: Objeto do tipo Aresta.
	   Retorno: Nenhum retorno.
	   Pre-condicao: a diferente de null.
	   Pos-condicao: Nenhuma.
	*/
	public void insereAresta (Aresta a) {
		// Adiciona a aresta na lista de adjacencia do vertice V
		lista_vet_adjacentes[a.getVert_v()].add(new VizinhoAdj(a.getVert_u(),a.getPeso()));
		
		// Ordena a lista de adjacencia do vertice V 
		Collections.sort(lista_vet_adjacentes[a.getVert_v()]);
		
		// Se o grafo nao for orientado, adiciona a aresta na direcao oposta para assim  nao possuir direcao
		if(!grafo_Orientado) {
			lista_vet_adjacentes[a.getVert_u()].add(new VizinhoAdj(a.getVert_v(),a.getPeso()));
			Collections.sort(lista_vet_adjacentes[a.getVert_u()]);
		}
	}

	/* Fucao auxiliar de visita da Busca em profundidade (DFS).
	   Entrada: Lista de adjacencia, inteiro indicando o indice, lista de vertices visitados.
	   Retorno: Nenhum retorno.
	   Pre-condicao: Nenhum.
	   Pos-condicao: Nenhuma.
	*/
	private void DFS_visit(List<VizinhoAdj> vertice, Integer i, List<Integer> visitVert) {
		cor[i] = Cores_grafo.cinza; // Marca o vertice como visitado (cor cinza)
		visitVert.add(i);// Adiciona o vertice na lista de visitados
		timestamp++;
		d[i] = timestamp;
		// Percorre os vertices adjacentes
		for (VizinhoAdj adj : vertice) {
			if(cor[adj.getVertice()] == Cores_grafo.branco) { // Se o vertice adjacente ainda nao foi visitado (cor branca)
				pi[adj.getVertice()] = i; // Define o vertice atual como pai do vertice adjacente
				DFS_visit(lista_vet_adjacentes[adj.getVertice()], adj.getVertice(), visitVert);  // Chama recursivamente para visitar o vertice adjacente
			}
		}
		cor[i] = Cores_grafo.preto; // Marca o vertice como totalmente processado (cor preta)
		timestamp++; // Atualiza o tempo de finalizacao do vertice
		f[i] = timestamp;
	}

	
	/* Busca em profundidade (DFS).
	   Entrada: Vertice de origem (Integer).
	   Retorno: Lista na ordem da visitacao dos vertices.
	   Pre-condicao: Vertice de origem.
	   Pos-condicao: Retorna uma lista com os vertices na ordem da visita.
	*/
	public List<Integer> BuscaProfundidade_DFS(Integer origem){
		
		cor  = new Cores_grafo[vertice];
		f  = new Integer[vertice];
		d  = new Integer[vertice];
		pi = new Integer[vertice];
		List<Integer> visitVert = new ArrayList<Integer>(); // Lista que armazenara a ordem de visita
		
		// inicializa os vetores de control
		for(int i = 0; i < vertice; i++) {
			cor[i] = Cores_grafo.branco;
			pi[i] = -1;
		}
		
		timestamp = 0;
		// Busca a partir do vertice de origem
		DFS_visit(lista_vet_adjacentes[origem], origem,visitVert);
		
		return visitVert;
	}

	/* Busca em Largura (BFS).
	   Entrada: Vertice de origem (int).
	   Retorno: Lista na ordem da visitacao dos vertices.
	   Pre-condicao: Vertice de origem.
	   Pos-condicao: Retorna uma lista com os vertices na ordem da visita.
	*/
	public List<Integer> BuscaPorLargura_BFS(Integer verticeOrigem){
		
		// Lista para armazenar a ordem de visita dos vertices
		List<Integer> visita_vertices = new ArrayList<Integer>(); // Fila para controlar a ordem de exploracao dos vertices
		Queue<Integer> q = new LinkedList<Integer>();
		cor = new Cores_grafo[vertice];
		pi = new Integer[vertice];
		d = new Integer[vertice];
		f = new Integer[vertice];
		// Inicializa todos os vertices como nao visitados
		for(int i = 0; i < vertice; i++) {
			if(i != verticeOrigem) {
				cor[i] = Cores_grafo.branco;
				d[i] = Integer.MAX_VALUE;
				pi[i] = -1;
			}
		}
		
		cor[verticeOrigem] = Cores_grafo.cinza;
		visita_vertices.add(verticeOrigem);
		pi[verticeOrigem] = -1;
		d[verticeOrigem] = 0;
		q.add(verticeOrigem);
		
		// Busca em largura
		while(!q.isEmpty()) {
			Integer v = q.peek();
			List<VizinhoAdj> aux = lista_vet_adjacentes[v];
			// Visita vizinhos do vertice u
			for (VizinhoAdj adjacencia : aux) {
				int info = adjacencia.getVertice();
				if(cor[info] == Cores_grafo.branco) { // Se o vertice ainda nao  visitado
					cor[info] = Cores_grafo.cinza;
					visita_vertices.add(info);
					d[info] = d[v] + 1;
					pi[info] = v;
					q.add(info);
				}
			}
			q.poll(); // Remove o vertice v da fila apos explorar seus vizinhos
			cor[v] = Cores_grafo.preto; // Explorado
		}

		return visita_vertices;
	}

	/* Inicializa os vetores auxiliares.  
	   Entrada: Vertice  (int).  
	   Retorno: Nenhum.  
	   Pre-condicao:  Vertice de origem.
	   Pos-condicao: Vetores inicializados. 
	*/  
	private void InicializarVertice(int vertOrigem) {
		for(int i = 0; i < vertice; i++) {
			d[i] =  Integer.MAX_VALUE;
			pi[i] = -1;
		}
		d[vertOrigem] = 0;
	}

	/* Metodo que atualiza a estimativa do menor caminho para um vertice.  
	   Entrada: Aresta a (nao nula).  
	   Retorno: Nenhum.  
	   Pre-condicao: aresta diferente de null.  
	   Pos-condicao: se for encontrado um caminho mais curto, a estimativa e atualizada. 
	*/ 
	private void Relax(Aresta a) {
		// Verifica se a distancia para o vertice w pode ser reduzida ao passar por v
		if(d[a.getVert_u()] > d[a.getVert_v()] + a.getPeso() && d[a.getVert_v()] != Integer.MAX_VALUE) {
			d[a.getVert_u()] = d[a.getVert_v()] + a.getPeso();// Atualiza a distancia minima 
			pi[a.getVert_u()] = a.getVert_v(); // Define o predecessor de w como v
		}
	}

	/* Retorna a aresta entre dois vertices (v,w).  
	   Entrada: Dois inteiros u e v (u >= 0, v >= 0).  
	   Retorno: Objeto Aresta se existir, caso contrario null.  
	   Pre-condicao: u >= 0, v >= 0.  
	   Pos-condicao: Retorna a aresta entre u e v, se existir. 
	*/
	private Aresta ObtemAresta(Integer v1, Integer w1) {
		List<VizinhoAdj> lista = lista_vet_adjacentes[v1];
		// Percorre a lista procurando uma aresta para o vértice v  
		for (VizinhoAdj adj : lista) {
			if(adj.getVertice() == w1) {
				return new Aresta(v1,w1,adj.getVertice_peso());
			}
		}
		return null;

	}


	/* Preenche o vetor com as arestas do grafo.  
	   Entrada: Vetor de arestas, variavel boolean
	   Retorno: Inteiro com a quantidade de arestas.  
	   Pre-condicao: Nenhum.  
	   Pos-condicao: Preenche o vetor de arestas e retorna a quantidade de arestas. 
	*/  
	private int PreencheArestas(Aresta aresta[], boolean aux) {
		int aux2 = 0;
		List<VizinhoAdj> listaAux;
		// Percorre todos os vértices do grafo 
		for(int i = 0; i < vertice; i++) {
			listaAux = lista_vet_adjacentes[i];
			// Para cada vertice percorre seus adj
			for (VizinhoAdj adjacencia : listaAux) {
				if( !aux) {
					// Se nao permitir repeticao de arestas, adiciona apenas arestas de i para v, onde v > i 
					if(adjacencia.getVertice() > i ) {
						aresta[aux2++] = new Aresta(i,adjacencia.getVertice(),adjacencia.getVertice_peso());
					}
				}else { // Se permitir repatecao add todas as arestas
					aresta[aux2++] = new Aresta(i,adjacencia.getVertice(),adjacencia.getVertice_peso());
				}
			}
		}
		return aux2;
	}

	/* Obtem as arestas do grafo.  
	   Entrada: Nenhuma.  
	   Retorno: Lista de arestas.  
	   Pre-condicao: Nenhuma.  
	   Pos-condicao: Retorna a lista de arestas do grafo. 
	*/  
	public List<Aresta> getArestas(){
		List<Aresta> l = new LinkedList<Aresta>();
		List<VizinhoAdj> aux;
		
		if(ehGrafoOrientado()) {
			// Se for orientado, percorre todos os vertices e suas adjacencias 
			for(int i = 0; i < vertice; i++) {
				aux = lista_vet_adjacentes[i];
				for (VizinhoAdj adjacencia : aux) {
					// Adiciona todas as arestas, com direcao (i -> v) 
					l.add(new Aresta(i,adjacencia.getVertice(),adjacencia.getVertice_peso()));
				}
			}
		}else {
			// Se nao for orientado
			for(int i = 0; i < vertice; i++) {
				aux = lista_vet_adjacentes[i];
				for (VizinhoAdj adjacencia : aux) {
					// Adiciona apenas as arestas (i -> v) onde v > i, para evitar duplicacao  
					if(adjacencia.getVertice() > i)
						l.add(new Aresta(i,adjacencia.getVertice(),adjacencia.getVertice_peso()));
				}
			}
		}
		return l;
	}

	/* Quantidade de arestas do grafo.  
	   Entrada: Nenhuma.  
	   Retorno: Interio.  
	   Pre-condicao: Nenhuma.  
	   Pos-condicao: Retorna a quantidade de arestas. 
	*/  
	public int ContadorDeArestas() {
		int quantArestas = 0;
		List<VizinhoAdj> vetAdj;
		for(int i = 0; i < vertice; i++) { // Percorre todos os vertices e adj
			vetAdj = lista_vet_adjacentes[i];
			for (VizinhoAdj adjacencia : vetAdj) {
				if(adjacencia.getVertice() > i) // Conta as arestas (i -> v) onde v > i para evitar duplicacao 
					quantArestas++;
			}
		}
		return quantArestas;
	}

	/* Bellman-Ford: Calcula o menor caminho  
	   Entrada: vertice de origem (int).  
	   Retorno: true se nao houver ciclo de peso negativo, false caso contrario.  
	   Pre-condicao: origem >= 0.  
	   Pos-condicao: Retorna false se houver ciclo de peso negativo, caso contrario calcula a menor distancia. 
	 */  
	public boolean BellmanFord(int vetOrigem) {
		d = new Integer[vertice];
		pi = new Integer[vertice];
		InicializarVertice(vetOrigem);
		Aresta aux[] = new Aresta[vertice * vertice];
		int quantArestas = PreencheArestas(aux,true);
		// Relaxa as arestas V-1 vezes  
		for(int i = 0; i < vertice -1; i++) {
			for(int j = 0; j < quantArestas; j++) {
				Relax(aux[j]);
			}
		}
		// Verifica ciclos de peso negativo  
		for(int i = 0; i < quantArestas; i++) {
			if(d[aux[i].getVert_u()] > d[aux[i].getVert_v()] + aux[i].getPeso() && d[aux[i].getVert_v()] != Integer.MAX_VALUE)
				return false;
		}
		// Imprime a orig des distancia e caminho  
		for(int i = 0; i < vertice; i++) {
			System.out.print("Origem	[  "+ vetOrigem + " ]	| destino [ " + i + " ]	| distancia [ " + d[i] +  " ]	| caminho [ ");
			ImprimeCaminhoArv(i);
			System.out.println(i + " ]");
		}

		return true;
	}

	/* Encontrar conjunto
	 * Busca o primeiro conjunto que contem o elemento  
	   Entrada: Lista de conjuntos (ArrayList<Conjunto<Integer>>) e o elemento a ser procurado (Integer).  
	   Retorno: O conjunto que contem o elemento, ou null se nao encontrar.  
	   Pre-condicao: elemento diferente de null.  
	   Pos-condicao: Retorna um conjunto existente ou null se o elemento nao for encontrado.  
	*/
	private ConjuntoDeElementos<Integer> EncontrarConjunto(ArrayList<ConjuntoDeElementos<Integer>> c, Integer elemento){

		for (ConjuntoDeElementos<Integer> conjunto : c) {
			if(conjunto.VerificaElementoConjunto(elemento)) { // Verifica se o conjunto atual contem o elemento 
				return conjunto;
			}
		}
		return null;
	}

	
	/* Kruskal: Calcula a arvore geradora minima (AGM).  
	   Entrada: Nenhuma.  
	   Retorno: Conjunto.  
	   Pre-condicao: Nenhuma.  
	   Pos-condicao: Retorna um conjunto com as arestas da AGM.  
	*/
	public ConjuntoDeElementos<Aresta> Kruskall() { 
		// Cria um array para armazenar todas as arestas do grafo 
		Aresta aresta[] = new Aresta[ContadorDeArestas()];
		int quantidade = PreencheArestas(aresta,false);
		ConjuntoDeElementos<Aresta> conjA = new ConjuntoDeElementos<Aresta>();  // Conjunto que armazenara as arestas da AGM
		ArrayList<ConjuntoDeElementos<Integer>> conjV = new ArrayList<ConjuntoDeElementos<Integer>>(); //Conjuntos disjuntos dos vertices  

		for(int i = 0; i < vertice; i++) {
			conjV.add(new ConjuntoDeElementos<Integer>(i));
		}
		Arrays.sort(aresta);  // Ordena as arestas em ordem crescente de peso 
		// Percorre as arestas ordenadas  
		for(int i = 0; i < quantidade; i++){
			 // Encontra os conjuntos dos vertices da aresta atual  
			ConjuntoDeElementos<Integer> u = EncontrarConjunto(conjV, aresta[i].getVert_v());
			ConjuntoDeElementos<Integer> v = EncontrarConjunto(conjV, aresta[i].getVert_u());
			// Se os vertices pertencem a conjuntos diferentes, adiciona a aresta na AGM
			if(!u.equals(v)) {
				conjA.JuntarConjuntos(new ConjuntoDeElementos<Aresta>(aresta[i])); // add a aresta 
				u.JuntarConjuntos(v);
				conjV.remove(v); // remove antigo  
			}
		}
		return conjA;
	}

	/* Imprime o caminho a partir do vertice n  
	   Entrada: v (int)  
	   Pre-condicao: v tenha uma valor >=0
	   Pos-condicao: Nenhuma  
	*/  
	private void ImprimeCaminhoArv(int vet) {
		 if (pi[vet] != -1) { // Se houver um predecessor definido  
		        ImprimeCaminhoArv(pi[vet]); // Chama recursivamente para o predecessor  
		        System.out.print(pi[vet] + " - "); // Imprime o vertice anterior no caminho  
		    }  
		
	}

	//imprime o grafo
	//Pr�-condi��es: nenhuma.
	//P�s-condi��es: nenhuma.
	/*public void imprimirGrafo() {
		for (int i = 0; i < vertice ; i++) {
			List<Adjacencia> l = lista_vet_adjacentes[i];
			for (Adjacencia adjacencia : l) {
				System.out.println(new Aresta(i,adjacencia.getVertice(),adjacencia.getVertice_peso()));
			}
		}
	}*/

	
	/* Desenha o grafo e gera uma imagem em formato PNG
	   Entrada: nome_arquivo (String) - nome do arquivo de saida
	   Pre-condicao: nome_arquivo != null
	   Pos-condicao: Nenhuma
	*/
	public void criaGrafo(String arq) {
		// Cria um grafo mutavel e define se e orientado ou nao
		MutableGraph grafo = mutGraph(arq).setDirected(this.ehGrafoOrientado());
		// Obtem todas as arestas do grafo
		List<Aresta> listaAresta = this.getArestas();
		// Para cada aresta, cria um link entre os nos correspondentes
		for (Aresta aresta : listaAresta){
			Link l = mutNode(aresta.getVert_u().toString()).linkTo();
			l = l.with(Style.BOLD, Label.of(aresta.getPeso().toString()), Color.BLACK);  // Adiciona um estilo ao link (em negrito, com o peso da aresta como rotulo)
			grafo.add(mutNode(aresta.getVert_v().toString()).addLink(l));
		}
		
		try {
			 // Gera a imagem do grafo em formato PNG e a salva 
			Graphviz.fromGraph(grafo).width(200).render(Format.PNG).toFile(new File("grafosdesenhados/" + arq + ".png"));
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
	}

	
	/* Desenha o grafo e gera uma imagem em formato PNG
	   estacando as arestas presentes em uma lista fornecida
	   Entrada: arq (String) - nome do arquivo de saida, listaArestas (List<Aresta>) - lista de arestas a serem destacadas
	   Pre-condicao: arq != null, listaArestas != null
	   Pos-condicao: Nenhuma
	*/
	public void criaGrafo(String arq, List<Aresta> listaArestas) {
		 // Cria um grafo mutável e define se é orientado ou não
		MutableGraph grafo = mutGraph(arq).setDirected(this.ehGrafoOrientado());
		 // Obtem todas as arestas do grafo
		List<Aresta> novaListaArestas = this.getArestas();
		// Para cada aresta, cria um link entre os nós correspondentes
		for (Aresta aresta : novaListaArestas){
			Link l = mutNode(aresta.getVert_u().toString()).linkTo(); // Cria o link entre os nós da aresta
			if(listaArestas.contains(aresta) || listaArestas.contains(new Aresta(aresta.getVert_u(),aresta.getVert_v(),aresta.getPeso()))) {  // Verifica se a aresta está na lista fornecida e altera a cor do link
				l = l.with(Style.BOLD, Label.of(aresta.getPeso().toString()), Color.DEEPPINK);

			}else {
				l = l.with(Style.BOLD, Label.of(aresta.getPeso().toString()), Color.BLACK); // Adiciona o link no grafo
			}
			grafo.add(mutNode(aresta.getVert_v().toString()).addLink(l));
		}

		try {
			Graphviz.fromGraph(grafo).width(200).render(Format.PNG).toFile(new File("grafosdesenhados/" + arq + ".png"));
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
	}
	
	/* Função para encontrar as componentes conexas utilizando DFS
	   Entrada: Nenhuma
	   Retorno: Lista de listas de inteiros, onde cada lista interna representa uma componente conexa do grafo
	   Pre-condição: Nenhuma
	   Pós-condição: Retorna as componentes conexas do grafo
	*/
	public List<List<Integer>> componentesConexas() {
	    List<List<Integer>> componentes = new ArrayList<>(); // Lista para armazenar as componentes conexas encontradas
	    boolean[] visitado = new boolean[vertice];  // Vetor para controlar os vértices visitados

	    // Itera sobre todos os vértices do grafo
	    for (int i = 0; i < vertice; i++) {
	        if (!visitado[i]) {  // Se o vet ainda nao foi visitado, inicie uma nova componente
	            List<Integer> componente = new ArrayList<>();
	            DFS_Modificada(i, visitado, componente);  // Realiza DFS a partir do vert i
	            componentes.add(componente);   // Adiciona a componente ao resultado
	        }
	    }
	    return componentes;  // Retorna a lista de componentes conexas
	}

	/* Função DFS para percorrer o grafo e marcar os vértices visitados
	   Entrada: u inteiro (vert de origem), visitado (boolean que e vetor que indica quais vert foram visitados), componente (lista de inteiros que armazena os vert da componente atual)
	   Retorno: Nenhum
	   Pre-condição: u >= 0, visitado é um vetor de tamanho igual ao número de vértices, componente é uma lista
	   Pós-condição: Os vértices visitados durante a busca DFS são marcados como visitados e adicionados à componente
	*/
	private void DFS_Modificada(int u, boolean[] visitado, List<Integer> componente) {
	    visitado[u] = true;  // Marca o vértice como visitado
	    componente.add(u);   // Adiciona o vértice à componente atual
	    
	    // Percorre os vizinhos do vértice u
	    for (VizinhoAdj adjacencia : lista_vet_adjacentes[u]) {
	        int v = adjacencia.getVertice(); // Obtém o vértice vizinho
	        if (!visitado[v]) { // Se o vértice vizinho ainda não foi visitado
	        	DFS_Modificada(v, visitado, componente);  // Chama recursivamente o DFS
	        }
	    }
	}
	
	/* Exibir as componentes conexas numeradas
	   Entrada: componentes (lista de componentes conexas, onde cada componente e uma lista de inteiros representando os vertices)
	   Retorno: Nenhum
	   Pre-condicao: componentes nao e nulo e contem pelo menos uma lista de inteiros
	   Pos-condicao: Exibe as componentes conexas 
	*/
	public void ExibirComponentesConexas(List<List<Integer>> componentes) {
	    for (int i = 0; i < componentes.size(); i++) {
	        List<Integer> componente = componentes.get(i);  // Pega a componente i
	        System.out.print("Componente " + (i + 1) + ": [ ");  // Imprime o número da componente
	        
	        // Imprime os vertices da componente
	        for (int j = 0; j < componente.size(); j++) {
	            System.out.print(componente.get(j));
	            if (j < componente.size() - 1) {
	                System.out.print(", ");  
	            }
	        }
	        System.out.print(" ]");  
	        System.out.println(); 
	    }
	}

	/* Exibir as componentes conexas em ordem crescente
	 * baseada no maior valor de cada componente
	   Entrada: componentes (lista de componentes conexas, onde cada componente e uma lista de inteiros representando os vertices)
	   Retorno: Nenhum
	   Pre-condicao: componentes nao e nulo e contem pelo menos uma lista de inteiros
	   Pos-condicao: Exibe as componentes conexas ordenadas em ordem decrescente com base no maior valor dos vertices de cada componente
	*/
	public void ExibirComponentesConexasCrescente(List<List<Integer>> componentes) {
	    // Ordena as componentes conexas em ordem decrescente, com base no maior valor dos vértices de cada componente
	    Collections.sort(componentes, new Comparator<List<Integer>>() {
	        @Override
	        public int compare(List<Integer> componente1, List<Integer> componente2) {
	            // Ordena com base no maior valor de cada componente
	            return Integer.compare(Collections.max(componente2), Collections.max(componente1));
	        }
	    });

	    // Imprime as componentes em ordem decrescente
	    for (int i = 0; i < componentes.size(); i++) {
	        List<Integer> componente = componentes.get(i);  // Pega a componente i
	        System.out.print("Componente " + (i + 1) + ": [");  // Imprime o número da componente
	        
	        // Imprime os vértices da componente separados por vírgula
	        for (int j = 0; j < componente.size(); j++) {
	            System.out.print(componente.get(j));
	            if (j < componente.size() - 1) {
	                System.out.print(", ");  // Adiciona vírgula entre os vértices, exceto no final
	            }
	        }
	        System.out.print(" ]");  // Imprime o número da componente
	        System.out.println();  // Quebra de linha após cada componente
	    }
	}
	
	
	
	
	/* Metodo para encontrar as componentes fortemente conexas (CFCs) usando o algoritmo de Tarjan
	   Entrada: arquivo (nome do arquivo a ser processado para desenhar o grafo)
	   Retorno: Nenhum
	   Pre-condicao: Nenhuma
	   Pos-condicao: Encontra as componentes fortemente conexas e as imprime na tela, ordenadas por tamanho decrescente.
	                 Também chama um método para desenhar o grafo com as CFCs.
	*/
	public void EncontrarCFCs(String arquivo){
        int[] disc = new int[vertice]; // Tempo de descoberta de cada vértice
        int[] low = new int[vertice];  // Menor tempo alcançável
        Arrays.fill(disc, -1); // Inicializa como não visitado
        Arrays.fill(low, -1);  // Inicializa como não visitado
        boolean[] inStack = new boolean[vertice]; // Marca os vértices na pilha
        Stack<Integer> stack = new Stack<>(); // Pilha para Tarjan
        List<List<Integer>> cfc = new ArrayList<>(); // Lista de componentes fortemente conexas

        // Realiza uma DFS para cada vértice não visitado
        for (int i = 0; i < vertice; i++) {
            if (disc[i] == -1) {
                dfsTarjan(i, disc, low, stack, inStack, cfc);
            }
        }

        // Ordena as componentes por tamanho decrescente
        cfc.sort((a, b) -> b.size() - a.size());

        // Formata e imprime o resultado
       // System.out.println("Componentes fortemente Conexas:");
        for (int i = 0; i < cfc.size(); i++) {
            System.out.print("Componente " + (i + 1) + ": [ ");
            System.out.print(cfc.get(i).toString().replaceAll("[\\[\\]]", "")); // Imprime os vértices de cada CFC
            System.out.print(" ]\n");
        }
        
        System.out.println("\n");
        DesenhaGrafoCFC(arquivo,cfc);
    }

	/* Metodo recursivo para realizar a busca em profundidade (DFS) do algoritmo de Tarjan
	   Entrada: 
	   - u: vértice atual
	   - disc: array com o tempo de descoberta dos vértices
	   - low: array com o menor tempo alcançável
	   - stack: pilha que mantém os vértices durante o processo de DFS
	   - inStack: array que marca os vértices que estão na pilha
	   - cfc: lista onde as componentes fortemente conexas são armazenadas
	   Retorno: Nenhum
	   Pre-condicao: A pilha de vértices é manipulada durante a execução da DFS.
	   Pos-condicao: A função identifica componentes fortemente conexas (CFCs) e as armazena em cfc.
	*/
    private void dfsTarjan(int u, int[] disc, int[] low, Stack<Integer> stack, boolean[] inStack, List<List<Integer>> cfc) {
        disc[u] = low[u] = timestamp++;
        stack.push(u);
        inStack[u] = true;

        // Percorre todos os vizinhos de u
        for (VizinhoAdj adj : lista_vet_adjacentes[u]) {
            int v = adj.getVertice();
            if (disc[v] == -1) {
                // Se v ainda não foi visitado, realiza DFS nele
                dfsTarjan(v, disc, low, stack, inStack, cfc);
                low[u] = Math.min(low[u], low[v]);
            } else if (inStack[v]) {
                // Se v está na pilha, ele faz parte da mesma SCC
                low[u] = Math.min(low[u], disc[v]);
            }
        }

        // Se u é a raiz de uma componente fortemente conexa
        if (disc[u] == low[u]) {
            List<Integer> componente = new ArrayList<>();
            int v;
            do {
                v = stack.pop();
                inStack[v] = false;
                componente.add(v);
            } while (v != u);
            Collections.sort(componente); // Ordena para manter a saída organizada
            cfc.add(componente);
        }
    }
	
	
    /* Desenha o grafo com as componentes fortemente conexas (CFCs).
     * Este método recebe o nome de um arquivo e uma lista de componentes fortemente conexas (CFCs), onde cada CFC é
     * representada por uma lista de vértices. O método gera cores aleatórias para cada componente, atribui essas cores
     * aos vértices do grafo, adiciona as arestas e desenha o grafo resultante com as CFCs visualmente diferenciadas.
     * O grafo é salvo como uma imagem PNG.
     * Entrada: string - nome do arq, lista de inteiro      * 
     * Saida: Nenhum.     * 
     * Pre-condicao: O arquivo de entrada e a lista de CFCs não devem ser nulos.
     * Pos-condicao: O grafo é desenhado com as CFCs diferenciadas por cores e salvo como uma imagem PNG.
     */
	public void DesenhaGrafoCFC(String nomeArquivo, List<List<Integer>> cfcList) { //cfcList: lista de componentes fortemente conexas, onde cada componente é uma lista de inteiros representando os vertces
	    MutableGraph G = mutGraph(nomeArquivo).setDirected(this.ehGrafoOrientado());
	
	    // Criação de uma lista de cores aleatórias e sem repetições
	    Set<Color> coresUsadas = new HashSet<>();
	    List<Color> cores = new ArrayList<>();
	    Random rand = new Random();
	
	    // Gerar cores aleatórias (valores entre 0 e 255 para RGB)
	    while (coresUsadas.size() < cfcList.size()) {
	        int r = rand.nextInt(256); // Gera valor aleatório entre 0 e 255 para o componente vermelho
	        int g = rand.nextInt(256); // Gera valor aleatório entre 0 e 255 para o componente verde
	        int b = rand.nextInt(256); // Gera valor aleatório entre 0 e 255 para o componente azul
	        Color novaCor = Color.rgb(r, g, b); // Usando a forma correta do construtor
	
	        if (!coresUsadas.contains(novaCor)) {
	            coresUsadas.add(novaCor);
	            cores.add(novaCor);
	        }
	    }
	
	    // Ordena as CFCs por tamanho (da maior para a menor)
	    List<List<Integer>> cfcOrdenada = new ArrayList<>(cfcList);
	    cfcOrdenada.sort((cfc1, cfc2) -> Integer.compare(cfc2.size(), cfc1.size())); // Ordena em ordem decrescente
	    
	    // Mapeia as cores para as CFCs
	    Map<Integer, Color> corVertice = new HashMap<>();
	    for (int i = 0; i < cfcOrdenada.size(); i++) {
	        Color cor = cores.get(i); // Escolhe uma cor da lista de cores aleatórias
	        for (Integer vertice : cfcOrdenada.get(i)) {
	            corVertice.put(vertice, cor); // Associa a cor ao vértice
	        }
	    }
	
	    // Imprime o resultado na console
	    /*for (int i = 0; i < cfcOrdenada.size(); i++) {
	        System.out.println("Componente " + (i + 1) + ":");
	        for (Integer vertice : cfcOrdenada.get(i)) {
	            System.out.print(vertice + " ");
	        }
	        System.out.println();
	    }*/
	
	    // Adiciona as arestas ao grafo e pinta os vértices de acordo com a CFC
	    List<Aresta> aux = this.getArestas();
	    for (Aresta aresta : aux) {
	        // A cor dos vértices de cada aresta será definida pela CFC à qual pertencem
	        Color corV = corVertice.getOrDefault(aresta.getVert_v(), Color.BLACK);
	        Color corW = corVertice.getOrDefault(aresta.getVert_u(), Color.BLACK);
	
	        // Conecta as arestas e define as cores
	        Link a = mutNode(aresta.getVert_u().toString())
	                .add(corW)  // Usando a classe Color da biblioteca guru.nidi.graphviz
	                .linkTo()
	                .with(Style.BOLD, Label.of(aresta.getPeso().toString()), Color.BLACK);
	        
	        G.add(mutNode(aresta.getVert_v().toString())
	                .add(corV)  // Usando a classe Color da biblioteca guru.nidi.graphviz
	                .addLink(a));
	    }
	
	    // Salva o grafo como imagem PNG
	    try {
	        Graphviz.fromGraph(G).width(600).render(Format.PNG)
	                .toFile(new File("grafosdesenhados/" + nomeArquivo + ".png"));
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	}
	
	
}
