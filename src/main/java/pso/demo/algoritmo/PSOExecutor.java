package pso.demo.algoritmo;

public class PSOExecutor {

    public static void main(String[] args) {
        int dimensoes = 2;
        int numParticulas = 30;
        int maxIteracoes = 1000;

        double[] limiteMinimo = { -10.0, -10.0 };
        double[] limiteMaximo = { 10.0, 10.0 };

        double wMax = 0.9;
        double wMin = 0.4;
        double c1 = 2.0;
        double c2 = 2.0;

        double fatorLimiteVelocidade = 0.2;

        Enxame.EstrategiaInercia estrategiaInercia = Enxame.EstrategiaInercia.DECAIMENTO_LINEAR;

        FuncaoFitness funcaoFitness = new FuncaoEspera();

        Enxame enxame = new Enxame(numParticulas, dimensoes, limiteMinimo, limiteMaximo,
                wMax, wMin, c1, c2, fatorLimiteVelocidade,
                estrategiaInercia, funcaoFitness);

        Visuallizacao visualizacao = new Visuallizacao(limiteMinimo, limiteMaximo);
        javax.swing.SwingUtilities.invokeLater(() -> visualizacao.exibirJanela());

        System.out.println("Iniciando o Algoritmo PSO...");
        System.out.println("Estratégia de Inércia: " + estrategiaInercia);
        System.out.println("Estratégia de Cooperação: LOCAL");

        enxame.inicializar();

        for (int iter = 0; iter < maxIteracoes; iter++) {

            enxame.avaliarEAtualizarMelhores();
            enxame.atualizarVelocidadesEPosicoes(iter, maxIteracoes);

            double melhorValor = enxame.getValorMelhorGlobal();

            if (iter % 10 == 0 || iter == maxIteracoes - 1) {
                System.out.printf("Iteração: %4d | Melhor Valor Encontrado: %.10f\n", iter + 1, melhorValor);
            }

            visualizacao.atualizarEstado(enxame.getParticulas(), enxame.getMelhorGlobal());

            try {
                Thread.sleep(40);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            if (melhorValor < 1e-8) {
                System.out.println("\nCritério de parada alcançado (Convergência prematura)!");
                System.out.printf("Iteração Final: %d | Melhor Valor Encontrado: %.10f\n", iter + 1, melhorValor);
                break;
            }
        }

        System.out.println("Algoritmo finalizado.");
    }
}
