package pso.demo.algoritmo;

/**
 * Função Esfera (Sphere Function).
 * f(x) = sum(x_i^2)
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
