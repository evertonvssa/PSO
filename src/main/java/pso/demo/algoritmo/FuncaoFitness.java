package pso.demo.algoritmo;

public interface FuncaoFitness {

    /**
     * Função Fitness.
     * 
     * @param posicao A posição atual da partícula no espaço .
     * @return O valor de aptidão.
     */
    double avaliar(double[] posicao);
}
