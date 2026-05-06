package pso.demo.algoritmo;

/**
 * Representa uma única partícula no enxame.
 */
public class Particula {
    private double[] posicao;
    private double[] velocidade;
    private double[] melhorPosicao;
    private double melhorValor;
    private double aptidaoAtual;

    public Particula(int dimensoes, double[] limiteMinimo, double[] limiteMaximo, double fatorLimiteVelocidade) {
        this.posicao = new double[dimensoes];
        this.velocidade = new double[dimensoes];
        this.melhorPosicao = new double[dimensoes];
        this.melhorValor = Double.MAX_VALUE; // Inicializa com o pior valor possível

        for (int i = 0; i < dimensoes; i++) {
            double range = limiteMaximo[i] - limiteMinimo[i];
            
            // Posição inicial: valores aleatórios dentro dos limites definidos
            this.posicao[i] = limiteMinimo[i] + Math.random() * range;
            
            // pBest inicial é a própria posição inicial
            this.melhorPosicao[i] = this.posicao[i];
            
            // Velocidade inicial: limite percentual do espaço
            double maxVel = range * fatorLimiteVelocidade;
            this.velocidade[i] = -maxVel + Math.random() * (2 * maxVel);
        }
    }

    public double[] getPosicao() {
        return posicao;
    }

    public double[] getVelocidade() {
        return velocidade;
    }

    public double[] getMelhorPosicao() {
        return melhorPosicao;
    }

    public double getMelhorValor() {
        return melhorValor;
    }

    public void setMelhorValor(double melhorValor) {
        this.melhorValor = melhorValor;
    }

    public double getAptidaoAtual() {
        return aptidaoAtual;
    }

    public void setAptidaoAtual(double aptidaoAtual) {
        this.aptidaoAtual = aptidaoAtual;
    }
}
