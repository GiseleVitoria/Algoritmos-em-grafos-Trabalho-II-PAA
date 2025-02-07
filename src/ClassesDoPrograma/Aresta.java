package ClassesDoPrograma;

public class Aresta implements Comparable<Aresta> {

	private Integer vert_v;
	private Integer vert_u;
	private Integer peso;
	
	/* Construtor 
	   Entrada: Dois inteiros (v e u) representando os vértices da aresta, e um inteiro (peso) representando o peso da aresta.
	   Retorno: Nenhum
	   Pre-condição: v >= 0, w >= 0, peso != null
	   Pós-condição: Inicializa a aresta com os vértices v e u e o peso fornecido
	*/
	public Aresta(Integer v, Integer u, Integer peso) {
		this.vert_v = v;
		this.vert_u = u;
		this.peso = peso;
	}
	/* Converte a aresta para uma string.
	   Entrada: Nenhuma
	   Retorno: String representando a aresta no formato (v, u)
	   Pre-condição: Nenhuma
	   Pós-condição: Retorna uma string com a representação da aresta
	*/
	@Override
	public String toString() {
		return "(" + vert_v + ", " + vert_u + ")";
	}

	/* Compara duas arestas com base no peso.
	   Entrada: Outra aresta do tipo Aresta
	   Retorno: -1 se o peso da aresta atual for menor, 1 se for maior, 0 se forem iguais
	   Pre-condição: arg0 != null
	   Pós-condição: Retorna a comparação do peso das arestas
	*/
	@Override
	public int compareTo(Aresta a) {
		if(this.peso < a.peso) {
			return -1;
		}else if(this.peso > a.peso) {
			return 1;
		}
		return 0;
	}

	/* Compara duas arestas.
	   Entrada: Um objeto do tipo Aresta
	   Retorno: true se as arestas forem iguais (mesmos vértices e peso), false caso contrário
	   Pre-condição: obj != null
	   Pós-condição: Retorna true se as arestas forem iguais, false se forem diferentes
	*/
	@Override
	public boolean equals(Object o) {
		Aresta aresta = (Aresta) o;
		return (this.vert_v == aresta.vert_v && this.vert_u == aresta.vert_u && this.peso == aresta.peso);
	}
	
	/* Obtém o vértice v da aresta.
	   Entrada: Nenhuma
	   Retorno: O vértice v da aresta
	   Pre-condição: Nenhuma
	   Pós-condição: Retorna o vértice v
	*/
	public Integer getVert_v() {
		return vert_v;
	}

	/* Obtém o vértice u da aresta.
	   Entrada: Nenhuma
	   Retorno: O vértice u da aresta
	   Pre-condição: Nenhuma
	   Pós-condição: Retorna o vértice u
	*/
	public Integer getVert_u() {
		return vert_u;
	}

	/* Obtém o peso da aresta.
	   Entrada: Nenhuma
	   Retorno: O peso da aresta
	   Pre-condição: Nenhuma
	   Pós-condição: Retorna o peso da aresta
	*/
	public Integer getPeso() {
		return peso;
	}

}
