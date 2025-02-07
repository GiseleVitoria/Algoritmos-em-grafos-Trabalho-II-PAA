package ClassesDoPrograma;

public class VizinhoAdj implements Comparable<VizinhoAdj>{

	private Integer vertice;  // Vertice adjacente
	private Integer vertice_peso;
	
	 /* Construtor .
	    Entrada: v (vertice adjacente), peso (peso da aresta)
	    Retorno: Nenhum
	    Pre-condicao: v >= 0, peso != null
	    Pos-condicao: Inicializa o objeto com o vertice e peso fornecidos
	 */
	public VizinhoAdj(Integer v, Integer peso) {
		super();
		this.vertice = v;
		this.vertice_peso = peso;
	}
	
	/*  Compara duas adjacencias com base no vertice.
	    Entrada: arg0 (outra instancia de VizinhoAdj)
	    Retorno: -1 se o vertice atual for menor, 1 se for maior, 0 se forem iguais
	    Pre-condicao: arg0 != null
	    Pos-condicao: Retorna um valor indicando a comparacao entre os vertices
	 */
	@Override
	public int compareTo(VizinhoAdj arg0) {
		// TODO Auto-generated method stub
		return this.vertice.compareTo(arg0.vertice);
	}
	
	/*  Converte o objeto para string.
	    Entrada: Nenhuma
	    Retorno: String representando a adjacencia
	    Pre-condicao: Nenhuma
	    Pos-condicao: Retorna a representacao textual da adjacencia
	 */
	@Override
	public String toString() {
		return "Adjacencia [v=" + vertice + ", peso=" + vertice_peso + "]";
	}
	
	/*  Obtem o vertice do elemento adjacente.
	    Entrada: Nenhuma
	    Retorno: Vertice 
	    Pre-condicao: Nenhuma
    	Pos-condicao: Retorna o vertice 
	 */
	public Integer getVertice() {
		return vertice;
	}
	/*  Define o vertice do elemento adjacente.
    	Entrada: Vertice a ser atribuido
	    Retorno: Nenhum
	    Pre-condicao: Nenhuma
	    Pos-condicao: Vertice e atualizado
	 */
	public void setVertice(Integer vertice) {
		this.vertice = vertice;
	}
	/*  Obtem o peso do elemento adjacente.
	    Entrada: Nenhuma
	    Retorno: Peso do vertice
	    Pre-condicao: Nenhuma
	    Pos-condicao: Retorna o peso
	 */		
	public Integer getVertice_peso() {
		return vertice_peso;
	}	
	/*  Define o peso do elemento adjacente 
	    Entrada: Peso a ser atribuido
	    Retorno: Nenhum
	    Pre-condicao: Nenhuma
	    Pos-condicao: Peso e atualizado
	 */
	public void setVertice_peso(Integer vertice_peso) {
		this.vertice_peso = vertice_peso;
	}

}
