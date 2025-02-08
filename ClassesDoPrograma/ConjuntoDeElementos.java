package ClassesDoPrograma;

import java.util.LinkedList;
import java.util.List;

public class ConjuntoDeElementos <T extends Comparable<T>>{

	private List<T> listaElementos;

	/* Construtor padrão do Conjunto.
	   Entrada: Nenhuma
	   Retorno: Nenhum
	   Pre-condição: Nenhuma
	   Pós-condição: Inicializa a lista de elementos como uma lista vazia
	*/
	public ConjuntoDeElementos() {
		listaElementos = new LinkedList<T>();
	}

	/* Construtor do Conjunto com um elemento inicial.
	   Entrada: Um elemento do tipo T
	   Retorno: Nenhum
	   Pre-condição: elemento != null
	   Pós-condição: Inicializa a lista de elementos e adiciona o elemento fornecido
	*/
	public ConjuntoDeElementos(T e) {
		this();
		listaElementos.add(e);
	}
	
	/* Insere um elemento no conjunto.
	   Entrada: Um elemento do tipo T
	   Retorno: Nenhum
	   Pre-condição: elemento != null
	   Pós-condição: O elemento é adicionado à lista de elementos do conjunto
	*/
	public void InsereConjunto(T e) {
		listaElementos.add(e);
	}
	
	/* Imprime os elementos do conjunto.
	   Entrada: Nenhuma
	   Retorno: Nenhum
	   Pre-condição: Nenhuma
	   Pós-condição: Os elementos do conjunto são impressos na saída padrão
	*/
	public void ImprimeConjunto() {
		for (T t : listaElementos) 
			System.out.print(t + " ");
		//System.out.println();
	}
	
	/* Retorna a lista de elementos do conjunto.
	   Entrada: Nenhuma
	   Retorno: Lista de elementos do tipo T
	   Pre-condição: Nenhuma
	   Pós-condição: Retorna a lista de elementos armazenados no conjunto
	*/
	public List<T> getElementos() {
		return listaElementos;
	}
	
	/* Juntar dois conjuntos.
	   Entrada: Outro conjunto do tipo Conjunto<T>
	   Retorno: Nenhum
	   Pre-condição: O conjunto passado não pode ser nulo
	   Pós-condição: Os elementos do conjunto fornecido são adicionados ao conjunto atual, sem repetições
	*/
	public void JuntarConjuntos(ConjuntoDeElementos<T> e_outro) {
		List<T> lista = e_outro.listaElementos;
		for (T t : lista) {
			if(!this.listaElementos.contains(t)) {
				this.InsereConjunto(t);
			}
		}
	}
	
	/* Verifica se um elemento está presente no conjunto.
	   Entrada: Um elemento do tipo T
	   Retorno: Booleano (true se o elemento estiver no conjunto, false caso contrário)
	   Pre-condição: O elemento não pode ser nulo
	   Pós-condição: Retorna true se o elemento estiver no conjunto, false caso contrário
	*/
	public boolean VerificaElementoConjunto(T e) {
		return listaElementos.contains(e);
	}
		
	/* Exclui elemento do conjunto.
	   Entrada: Um elemento do tipo T
	   Retorno: Nenhum
	   Pre-condição: O elemento não pode ser nulo
	   Pós-condição: O elemento é removido do conjunto, se existir
	*/
	public void ExcluiEmentoConjunto(T elemento) {
		listaElementos.remove(elemento);
	}	
	
	/* Compara dois conjuntos.
	   Entrada: Um objeto do tipo Conjunto<T>
	   Retorno: Booleano (true se os conjuntos forem iguais, false se forem diferentes)
	   Pre-condição: O objeto não pode ser nulo
	   Pós-condição: Retorna true se os conjuntos forem iguais, false caso contrário
	*/
	@Override
	public boolean equals(Object obj) {
		ConjuntoDeElementos<T> other = (ConjuntoDeElementos<T>) obj;
		if(this.listaElementos.size() != other.listaElementos.size()) {
			return false;
		}
		return this.listaElementos.equals(other.listaElementos);
	}
	
}
