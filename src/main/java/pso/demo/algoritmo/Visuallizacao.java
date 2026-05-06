package pso.demo.algoritmo;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class Visuallizacao extends JPanel {
    private List<Particula> particulas;
    private double[] melhorGlobal;
    private double[] limiteMinimo;
    private double[] limiteMaximo;

    public Visuallizacao(double[] limiteMinimo, double[] limiteMaximo) {
        this.limiteMinimo = limiteMinimo;
        this.limiteMaximo = limiteMaximo;
        setPreferredSize(new Dimension(600, 600));
        setBackground(Color.WHITE);
    }

    public void atualizarEstado(List<Particula> particulas, double[] melhorGlobal) {
        this.particulas = particulas;
        if (melhorGlobal != null) {
            this.melhorGlobal = melhorGlobal.clone();
        }
        repaint(); 
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        if (particulas == null) return;

        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int largura = getWidth();
        int altura = getHeight();

        g2d.setColor(Color.LIGHT_GRAY);
        int centroX = mapearX(0, largura);
        int centroY = mapearY(0, altura);
        g2d.drawLine(0, centroY, largura, centroY); 
        g2d.drawLine(centroX, 0, centroX, altura); 

        g2d.setColor(new Color(0, 102, 204, 180)); 
        for (Particula p : particulas) {
            int px = mapearX(p.getPosicao()[0], largura);
            int py = mapearY(p.getPosicao()[1], altura);
            g2d.fillOval(px - 3, py - 3, 6, 6); 
        }

        if (melhorGlobal != null) {
            int gx = mapearX(melhorGlobal[0], largura);
            int gy = mapearY(melhorGlobal[1], altura);
            
            g2d.setColor(Color.RED);
            g2d.fillOval(gx - 4, gy - 4, 8, 8);
            
            g2d.setColor(new Color(255, 0, 0, 100));
            g2d.drawOval(gx - 10, gy - 10, 20, 20);
            g2d.drawOval(gx - 15, gy - 15, 30, 30);
        }
    }

    private int mapearX(double x, int largura) {
        double range = limiteMaximo[0] - limiteMinimo[0];
        return (int) (((x - limiteMinimo[0]) / range) * largura);
    }

    private int mapearY(double y, int altura) {
        double range = limiteMaximo[1] - limiteMinimo[1];
        return altura - (int) (((y - limiteMinimo[1]) / range) * altura);
    }

    public void exibirJanela() {
        JFrame frame = new JFrame("Visualização PSO");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(this);
        frame.pack();
        frame.setLocationRelativeTo(null); 
        frame.setVisible(true);
    }
}
