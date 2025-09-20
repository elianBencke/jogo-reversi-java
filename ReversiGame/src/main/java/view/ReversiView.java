package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.geom.Ellipse2D;

public class ReversiView extends JFrame {
    private JButton botaoReiniciar;
    private JLabel labelStatus;
    private JLabel labelPontuacaoPreto;
    private JLabel labelPontuacaoBranco;
    private JButton[][] botoesTabuleiro;
    private static final int TAMANHO_TABULEIRO = 8;


    public ReversiView() {
        setTitle("Reversi");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Painel Superior (Status e Pontuação)
        JPanel painelSuperior = new JPanel(new BorderLayout());
        labelStatus = new JLabel("Status: ", SwingConstants.CENTER);
        painelSuperior.add(labelStatus, BorderLayout.CENTER);

        JPanel painelPontuacao = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        labelPontuacaoPreto = new JLabel("Preto: 2");
        labelPontuacaoBranco = new JLabel("Branco: 2");
        painelPontuacao.add(labelPontuacaoPreto);
        painelPontuacao.add(labelPontuacaoBranco);
        painelSuperior.add(painelPontuacao, BorderLayout.SOUTH);
        
        add(painelSuperior, BorderLayout.NORTH);

        // Painel do Tabuleiro
        JPanel painelTabuleiro = new JPanel(new GridLayout(TAMANHO_TABULEIRO, TAMANHO_TABULEIRO));
        botoesTabuleiro = new JButton[TAMANHO_TABULEIRO][TAMANHO_TABULEIRO];
        
        for (int i = 0; i < TAMANHO_TABULEIRO; i++) {
            for (int j = 0; j < TAMANHO_TABULEIRO; j++) {
                JButton botao = new JButton();
                botao.setPreferredSize(new Dimension(60, 60));
                botao.setBackground(new Color(0, 102, 0));
                botoesTabuleiro[i][j] = botao;
                painelTabuleiro.add(botao);
            }
        }
        add(painelTabuleiro, BorderLayout.CENTER);

        // Painel Inferior com o botão de reiniciar
        JPanel painelInferior = new JPanel();
        botaoReiniciar = new JButton("Reiniciar Jogo");
        painelInferior.add(botaoReiniciar);
        add(painelInferior, BorderLayout.SOUTH);
        
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    /**
     * Método para adicionar o listener ao botão de reiniciar.
     */
    public void addReiniciarListener(ActionListener listener) {
        botaoReiniciar.addActionListener(listener);
    }
    
    public void addBotaoListener(ActionListener listener, int linha, int coluna) {
        botoesTabuleiro[linha][coluna].setActionCommand(linha + "," + coluna);
        botoesTabuleiro[linha][coluna].addActionListener(listener);
    }
    
    public void setStatus(String status) {
        labelStatus.setText("Status: " + status);
    }
    
    public void setPontuacao(int preto, int branco) {
        labelPontuacaoPreto.setText("Preto: " + preto);
        labelPontuacaoBranco.setText("Branco: " + branco);
    }
    
    public void desenharTabuleiro(int[][] tabuleiro) {
        for (int i = 0; i < tabuleiro.length; i++) {
            for (int j = 0; j < tabuleiro[i].length; j++) {
                int valor = tabuleiro[i][j];
                if (valor == 1) {
                    botoesTabuleiro[i][j].setIcon(criarCirculo(Color.BLACK));
                } else if (valor == -1) {
                    botoesTabuleiro[i][j].setIcon(criarCirculo(Color.WHITE));
                } else {
                    botoesTabuleiro[i][j].setIcon(null);
                }
            }
        }
    }
    
    public void mostrarFimDeJogo(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Fim de Jogo", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private Icon criarCirculo(Color cor) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(cor);
                int diametro = Math.min(getIconWidth(), getIconHeight());
                int offsetX = (c.getWidth() - diametro) / 2;
                int offsetY = (c.getHeight() - diametro) / 2;
                g2d.fill(new Ellipse2D.Double(offsetX, offsetY, diametro, diametro));
                g2d.dispose();
            }

            @Override
            public int getIconWidth() {
                return 40;
            }

            @Override
            public int getIconHeight() {
                return 40;
            }
        };
    }
}