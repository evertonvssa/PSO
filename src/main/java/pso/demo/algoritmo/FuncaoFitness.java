package pso.demo.algoritmo;

public interface FuncaoFitness {
    
    /**
     * Avalia a aptidão (fitness) de uma dada posição.
     * 
     * @param posicao A posição atual da partícula no espaço de busca.
     * @return O valor de aptidão (quanto menor, melhor, em problemas de minimização).
     */
    double avaliar(double[] posicao);
}
