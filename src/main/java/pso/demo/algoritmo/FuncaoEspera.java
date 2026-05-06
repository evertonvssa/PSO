package pso.demo.algoritmo;

/**
 * Implementação da Função Esfera (Sphere Function).
 * f(x) = sum(x_i^2)
 * É uma função clássica de teste para algoritmos de otimização contínua.
 * O mínimo global é 0, que ocorre na origem (0, 0, ..., 0).
 */
public class FuncaoEspera implements FuncaoFitness {

    @Override
    public double avaliar(double[] posicao) {
        double soma = 0.0;
        for (double val : posicao) {
            soma += val * val;
        }
        return soma;
    }
}
