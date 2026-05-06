package pso.demo.algoritmo;

import java.util.ArrayList;
import java.util.List;

public class Enxame {
    public enum EstrategiaInercia { CONSTANTE, DECAIMENTO_LINEAR }
    
    private List<Particula> particulas;
    private double[] melhorGlobal;
    private double valorMelhorGlobal;

    private int numParticulas;
    private int dimensoes;
    private double[] limiteMinimo;
    private double[] limiteMaximo;
    private double wMax;
    private double wMin;
    private double c1;
    private double c2;
    private double fatorLimiteVelocidade;
    private EstrategiaInercia estrategiaInercia;
    private FuncaoFitness funcaoFitness;

    public Enxame(int numParticulas, int dimensoes, double[] limiteMinimo, double[] limiteMaximo,
                 double wMax, double wMin, double c1, double c2, double fatorLimiteVelocidade,
                 EstrategiaInercia estrategiaInercia,
                 FuncaoFitness funcaoFitness) {
        this.numParticulas = numParticulas;
        this.dimensoes = dimensoes;
        this.limiteMinimo = limiteMinimo;
        this.limiteMaximo = limiteMaximo;
        this.wMax = wMax;
        this.wMin = wMin;
        this.c1 = c1;
        this.c2 = c2;
        this.fatorLimiteVelocidade = fatorLimiteVelocidade;
        this.estrategiaInercia = estrategiaInercia;
        this.funcaoFitness = funcaoFitness;
        
        this.particulas = new ArrayList<>();
        this.melhorGlobal = new double[dimensoes];
        this.valorMelhorGlobal = Double.MAX_VALUE;
    }

    public void inicializar() {
        for (int i = 0; i < numParticulas; i++) {
            particulas.add(new Particula(dimensoes, limiteMinimo, limiteMaximo, fatorLimiteVelocidade));
        }
    }

    public void avaliarEAtualizarMelhores() {
        for (Particula p : particulas) {
            double aptidao = funcaoFitness.avaliar(p.getPosicao());
            p.setAptidaoAtual(aptidao);

            if (aptidao < p.getMelhorValor()) {
                p.setMelhorValor(aptidao);
                System.arraycopy(p.getPosicao(), 0, p.getMelhorPosicao(), 0, dimensoes);
            }

            if (aptidao < valorMelhorGlobal) {
                valorMelhorGlobal = aptidao;
                System.arraycopy(p.getPosicao(), 0, melhorGlobal, 0, dimensoes);
            }
        }
    }

    public void atualizarVelocidadesEPosicoes(int iteracaoAtual, int maxIteracoes) {
        double w;
        if (estrategiaInercia == EstrategiaInercia.CONSTANTE) {
            w = wMax;
        } else {
            w = (wMax - wMin) * ((double) (maxIteracoes - iteracaoAtual) / maxIteracoes) + wMin;
        }

        for (int i = 0; i < particulas.size(); i++) {
            Particula p = particulas.get(i);
            
            // Modo Local: Usa o melhor da vizinhança em anel
            Particula pAnterior = particulas.get((i - 1 + numParticulas) % numParticulas);
            Particula pProximo = particulas.get((i + 1) % numParticulas);

            double[] alvoSocial = p.getMelhorPosicao();
            double melhorValorLocal = p.getMelhorValor();

            if (pAnterior.getMelhorValor() < melhorValorLocal) {
                alvoSocial = pAnterior.getMelhorPosicao();
                melhorValorLocal = pAnterior.getMelhorValor();
            }
            if (pProximo.getMelhorValor() < melhorValorLocal) {
                alvoSocial = pProximo.getMelhorPosicao();
            }

            double[] v = p.getVelocidade();
            double[] pos = p.getPosicao();
            double[] melhorPos = p.getMelhorPosicao();

            for (int d = 0; d < dimensoes; d++) {
                double r1 = Math.random();
                double r2 = Math.random();

                v[d] = w * v[d] + 
                       c1 * r1 * (melhorPos[d] - pos[d]) + 
                       c2 * r2 * (alvoSocial[d] - pos[d]);

                double maxVel = (limiteMaximo[d] - limiteMinimo[d]) * fatorLimiteVelocidade;
                if (v[d] > maxVel) v[d] = maxVel;
                if (v[d] < -maxVel) v[d] = -maxVel;

                pos[d] += v[d];

                if (pos[d] > limiteMaximo[d]) {
                    pos[d] = limiteMaximo[d];
                    v[d] = 0;
                } else if (pos[d] < limiteMinimo[d]) {
                    pos[d] = limiteMinimo[d];
                    v[d] = 0;
                }
            }
        }
    }

    public List<Particula> getParticulas() {
        return particulas;
    }

    public double[] getMelhorGlobal() {
        return melhorGlobal;
    }

    public double getValorMelhorGlobal() {
        return valorMelhorGlobal;
    }
}
