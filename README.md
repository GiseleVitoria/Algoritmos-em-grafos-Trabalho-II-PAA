# Implementação de Algoritmos em Grafos

## 📌 Sobre o Projeto

Projeto acadêmico desenvolvido na disciplina de Projeto e Análise de Algoritmos (PAA), do curso de Ciência da Computação da Universidade Estadual do Oeste do Paraná (UNIOESTE).

O projeto consiste no desenvolvimento de um programa em Java para implementação, processamento e visualização de algoritmos em grafos orientados e não orientados.

O sistema permite carregar grafos a partir de arquivos de texto, executar diferentes algoritmos e apresentar seus resultados tanto no terminal quanto por meio de representações gráficas utilizando Graphviz.

## 🎯 Objetivos

- Implementar algoritmos clássicos da teoria dos grafos;
- Desenvolver estruturas de dados próprias para representação de grafos;
- Aplicar algoritmos de busca e otimização;
- Calcular caminhos mínimos e árvores geradoras mínimas;
- Identificar componentes conexas e fortemente conexas;
- Representar graficamente os grafos e os resultados dos algoritmos;
- Aplicar conceitos de programação e análise de algoritmos.

## 🛠️ Tecnologias Utilizadas

- Java
- Graphviz
- Programação Orientada a Objetos (POO)
- Estruturas de Dados
- Teoria dos Grafos

## ⚙️ Funcionalidades

- Carregamento de grafos por arquivos de texto;
- Representação de grafos orientados e não orientados;
- Suporte a arestas com pesos positivos e negativos;
- Interface interativa por meio do terminal;
- Visualização gráfica dos vértices, arestas e respectivos pesos;
- Execução de diferentes algoritmos sobre o mesmo grafo;
- Validação da compatibilidade entre o algoritmo e o grafo carregado;
- Apresentação dos resultados no terminal e em representações gráficas.

## 📚 Algoritmos Implementados

| Algoritmo | Descrição |
|---|---|
| Busca em Profundidade (DFS) | Percorre os vértices explorando cada caminho em profundidade antes de retornar. |
| Busca em Largura (BFS) | Percorre os vértices por níveis a partir de um vértice de origem. |
| Bellman-Ford | Calcula os caminhos mínimos a partir de um vértice de origem e identifica ciclos negativos alcançáveis. |
| Kruskal | Calcula uma árvore geradora mínima selecionando arestas de menor peso sem formar ciclos. |
| Prim | Calcula uma árvore geradora mínima a partir da expansão progressiva de uma árvore. |
| Componentes Conexas | Identifica grupos de vértices conectados em grafos não orientados. |
| Tarjan | Identifica componentes fortemente conexas em grafos orientados. |

## 📂 Formato dos Arquivos de Entrada

Os grafos são carregados a partir de arquivos de texto (`.txt`), contendo as seguintes informações:

- `orientado=sim` ou `orientado=nao`: define o tipo do grafo;
- `V`: representa a quantidade de vértices;
- `(u,v):peso`: representa uma aresta entre os vértices `u` e `v`, com seu respectivo peso.

### Exemplo de Grafo Orientado

```txt
orientado=sim
V=5
(0,1):11
(0,2):-4
(1,3):-5
(2,4):7
(3,0):2
(3,2):8
(4,2):19
```

### Exemplo de Grafo Não Orientado

```txt
orientado=nao
V=7
(0,2):8
(0,3):5
(0,5):11
(1,3):2
(1,4):18
(2,3):7
(2,5):4
(2,4):3
(4,5):-1
(4,6):5
(5,6):17
```

## 📊 Visualização e Resultados

A biblioteca Graphviz foi utilizada para gerar representações gráficas dos grafos, facilitando a interpretação das estruturas e dos resultados obtidos durante a execução dos algoritmos.

### Representação de Grafo Orientado

Visualização dos vértices, pesos e arestas direcionadas do grafo.

<!-- ![Grafo Orientado](images/grafo-orientado.png) -->

### Representação de Grafo Não Orientado

Visualização das conexões entre os vértices e seus respectivos pesos.

<!-- ![Grafo Não Orientado](images/grafo-nao-orientado.png) -->

### Busca em Profundidade e Busca em Largura

Apresentação da ordem de visitação dos vértices a partir de um vértice de origem informado pelo usuário.

<!-- ![DFS e BFS](images/buscas.png) -->

### Algoritmo de Bellman-Ford

Apresentação dos menores caminhos entre o vértice de origem e os demais vértices do grafo, incluindo suas respectivas distâncias e a identificação de ciclos negativos.

<!-- ![Bellman-Ford](images/bellman-ford.png) -->

### Árvore Geradora Mínima — Kruskal

Representação gráfica da árvore geradora mínima, destacando com uma cor diferente as arestas selecionadas pelo algoritmo.

<!-- ![Kruskal](images/kruskal.png) -->

### Árvore Geradora Mínima — Prim

Identificação das arestas que conectam os vértices do grafo com o menor custo total possível.

<!-- ![Prim](images/prim.png) -->

### Componentes Conexas

Identificação dos grupos de vértices conectados em um grafo não orientado, apresentados em ordem decrescente de tamanho.

<!-- ![Componentes Conexas](images/componentes-conexas.png) -->

### Componentes Fortemente Conexas — Tarjan

Representação gráfica das componentes fortemente conexas, utilizando cores diferentes para identificar cada grupo de vértices.

<!-- ![Tarjan](images/tarjan.png) -->

## 🚀 Como Executar o Projeto

### Pré-requisitos

- Java Development Kit (JDK);
- Dependências da biblioteca Graphviz utilizadas no projeto;
- Ambiente de desenvolvimento Java ou terminal.

### Execução

1. Clone ou faça o download deste repositório;
2. Abra o projeto em seu ambiente de desenvolvimento Java;
3. Configure as dependências necessárias;
4. Execute a classe principal do programa;
5. Carregue um arquivo de texto contendo as informações do grafo;
6. Selecione o algoritmo desejado no menu;
7. Visualize os resultados apresentados pelo programa.

## 🧠 Conhecimentos Adquiridos

Durante o desenvolvimento deste projeto, foram aplicados e aprofundados conhecimentos relacionados a:

- Teoria dos grafos;
- Implementação de estruturas de dados;
- Listas de adjacência;
- Algoritmos de busca e percurso;
- Algoritmos gulosos;
- Algoritmos de caminhos mínimos;
- Árvores geradoras mínimas;
- Recursividade;
- Programação Orientada a Objetos;
- Manipulação e leitura de arquivos;
- Visualização gráfica de dados;
- Análise de algoritmos;
- Lógica de programação e resolução de problemas.

## 🎓 Informações Acadêmicas

- **Disciplina:** Projeto e Análise de Algoritmos (PAA)
- **Trabalho:** Trabalho Prático II
- **Ano:** 2025
