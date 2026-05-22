# 🌌 Particle Swarm Optimization (PSO) - Otimização por Enxame de Partículas

Este repositório contém uma implementação robusta e interativa em **Java** do algoritmo de otimização **Otimização por Enxame de Partículas (Particle Swarm Optimization - PSO)**. O PSO é uma metaheurística bioinspirada no comportamento social e de movimento coletivo de bandos de pássaros ou cardumes de peixes, amplamente utilizada para resolver problemas de otimização global de parâmetros contínuos.

---

## 💡 Como Funciona o Algoritmo PSO nesta Implementação

O PSO simula um grupo de partículas (candidatos a solução) que "voam" pelo espaço de busca multi-dimensional. A cada iteração, as partículas ajustam suas posições e velocidades com base em sua própria experiência histórica e na experiência de seus vizinhos.

Nesta implementação específica, foram adotadas estratégias avançadas para melhorar a convergência e evitar ótimos locais:

1. **Topologia de Vizinhança Local (Modo Anel / Ring Topology):**
   Diferente do PSO global clássico (onde cada partícula é influenciada diretamente pelo melhor indivíduo de todo o enxame - $gBest$), esta implementação utiliza uma **vizinhança local em anel** (`lBest`).
   * Para cada partícula $i$, o componente social de atração (`alvoSocial`) é selecionado comparando o melhor histórico da própria partícula $i$, da sua vizinha da esquerda ($i-1$) e da sua vizinha da direita ($i+1$).
   * Essa topologia local promove uma maior diversidade na exploração do espaço de busca (*exploration*) e ajuda a mitigar a convergência prematura para mínimos locais.

2. **Estratégias de Peso de Inércia ($w$):**
   O peso de inércia controla a influência da velocidade anterior na velocidade atual. O enxame suporta duas estratégias:
   * **`CONSTANTE`:** O valor de inércia permanece fixo em $w_{Max}$ durante todo o processo.
   * **`DECAIMENTO_LINEAR`:** O valor de inércia decai linearmente de $w_{Max}$ para $w_{Min}$ ao longo das iterações:
     $$w = (w_{Max} - w_{Min}) \cdot \left(\frac{\text{maxIteracoes} - \text{iteracaoAtual}}{\text{maxIteracoes}}\right) + w_{Min}$$
     Isso equilibra o algoritmo para realizar buscas globais intensas nas fases iniciais e refinar a busca localmente (foco em *exploitation*) nas fases finais.

3. **Controle Estrito de Fronteiras e Velocidade:**
   * **Limite de Velocidade:** A velocidade máxima em cada dimensão é limitada a uma porcentagem (`fatorLimiteVelocidade`, ex: 20%) do limite total do espaço de busca, evitando oscilações excessivas.
   * **Tratamento de Bordas (Boundary Clamping):** Se uma partícula ultrapassa os limites permitidos do espaço de busca, sua posição é travada no limite máximo ou mínimo e sua velocidade naquela dimensão é zerada, impedindo o enxame de dispersar para áreas inválidas.

---

## 🎯 Função Objetivo: Esfera (Sphere Function)

O algoritmo está configurado para minimizar a **Função Esfera** (nomeada no código como `FuncaoEspera`):

$$f(\mathbf{x}) = \sum_{i=1}^{D} x_i^2$$

Onde:
* **Dimensões ($D$):** Configurado para $2$ dimensões ($x, y$), permitindo a visualização gráfica em 2D.
* **Espaço de Busca:** $[-10.0, 10.0]$ para cada dimensão.
* **Mínimo Global ideal:** $f(0, 0) = 0$ na origem $(0, 0)$.

---

## 📂 Estrutura de Arquivos

O projeto está estruturado em pacotes seguindo as melhores práticas Java dentro do padrão Maven:

```text
src/main/java/pso/demo/
├── DemoApplication.java          # Classe principal (Spring Boot Application)
└── algoritmo/
    ├── Particula.java            # Representa uma partícula individual (posição, velocidade, pBest)
    ├── Enxame.java               # Gerencia a população de partículas, inércia e as atualizações de movimento
    ├── FuncaoFitness.java        # Interface genérica para funções de aptidão
    ├── FuncaoEspera.java         # Implementação da Função Sphere (Esfera) f(x, y) = x² + y²
    ├── PSOExecutor.java          # Ponto de entrada executável que configura os parâmetros e executa as iterações
    └── Visuallizacao.java        # Interface gráfica interativa (Swing/AWT) para renderização do enxame
```

---

## ⚙️ Parâmetros do Algoritmo

No arquivo `PSOExecutor.java`, o algoritmo vem parametrizado com os seguintes valores ideais:

```java
int dimensoes = 2;              // Quantidade de dimensões do problema (X, Y)
int numParticulas = 30;         // Tamanho do enxame (número de partículas)
int maxIteracoes = 1000;        // Limite máximo de ciclos/gerações

double[] limiteMinimo = { -10.0, -10.0 }; // Limites inferiores de busca
double[] limiteMaximo = { 10.0, 10.0 };   // Limites superiores de busca

double wMax = 0.9;              // Peso de inércia máximo
double wMin = 0.4;              // Peso de inércia mínimo
double c1 = 2.0;                // Coeficiente cognitivo (atração para o próprio pBest)
double c2 = 2.0;                // Coeficiente social (atração para o melhor vizinho da topologia local)
double fatorLimiteVelocidade = 0.2; // Velocidade máxima restrita a 20% do range da dimensão

Enxame.EstrategiaInercia estrategiaInercia = Enxame.EstrategiaInercia.DECAIMENTO_LINEAR;
```

---

## 🖥️ Visualização em Tempo Real

A classe `Visuallizacao` implementa uma interface em **Java Swing** que abre uma janela gráfica de $600 \times 600$ pixels. A renderização exibe:
* **Eixos Cartesianos:** Linhas cinzas representando os eixos $X$ e $Y$.
* **Partículas do Enxame:** Representadas por pequenos círculos azuis translúcidos em movimento dinâmico.
* **Melhor Global ($gBest$):** Exibido como um ponto vermelho destacado cercado por anéis concêntricos que indicam o centro de convergência atual do enxame.

Essa interface ajuda a observar graficamente o efeito das forças física-cognitivas e sociais agindo no enxame em tempo real (atualizado a cada 40ms).

---

## 🚀 Como Executar o Projeto

O projeto é gerenciado com o **Maven** e construído com **Spring Boot** e **Java 25**. Certifique-se de ter o JDK instalado.

### Opção 1: Executando via Maven (Recomendado)

Você pode compilar e rodar a aplicação executando a classe `PSOExecutor` diretamente. Na raiz do projeto, execute o script do Maven Wrapper:

```bash
# Permissão de execução no script (se necessário)
chmod +x mvnw

# Executar o projeto compilando e iniciando a classe que contém o método main do PSO
./mvnw compile exec:java -Dexec.mainClass="pso.demo.algoritmo.PSOExecutor"
```

### Opção 2: Compilando e Executando Manualmente com `javac`

Caso prefira rodar sem o Maven, você pode compilar todas as classes Java para um diretório e executar diretamente:

```bash
# Cria o diretório de destino das classes compiladas
mkdir -p bin

# Compila as classes
javac -d bin src/main/java/pso/demo/algoritmo/*.java

# Executa o algoritmo
java -cp bin pso.demo.algoritmo.PSOExecutor
```

---

## 📈 Exemplo de Saída no Terminal

Ao iniciar a execução, as informações do algoritmo e a evolução serão logadas no console em paralelo com a janela gráfica de exibição das partículas:

```text
Iniciando o Algoritmo PSO...
Estratégia de Inércia: DECAIMENTO_LINEAR
Estratégia de Cooperação: LOCAL
Iteração:    1 | Melhor Valor Encontrado: 1.2589324082
Iteração:   11 | Melhor Valor Encontrado: 0.1245039281
Iteração:   21 | Melhor Valor Encontrado: 0.0094830129
Iteração:   31 | Melhor Valor Encontrado: 0.0003291845
Iteração:   41 | Melhor Valor Encontrado: 0.0000084729
Iteração:   51 | Melhor Valor Encontrado: 0.0000001092

Critério de parada alcançado (Convergência prematura)!
Iteração Final: 58 | Melhor Valor Encontrado: 0.0000000078
Algoritmo finalizado.
```
