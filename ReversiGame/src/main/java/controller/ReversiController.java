package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import model.ReversiModel;
import view.ReversiView;

public class ReversiController {
    private ReversiModel model;
    private ReversiView view;

    public ReversiController(ReversiModel model, ReversiView view) {
        this.model = model;
        this.view = view;
        adicionarListeners();
    }

    private void adicionarListeners() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                view.addBotaoListener(new TabuleiroListener(), i, j);
            }
        }
        view.addReiniciarListener(e -> model.reiniciarJogo());
    }
    
    private void handleJogada(int linha, int coluna) {
        if (model.isJogadaValida(linha, coluna)) {
            model.fazerJogada(linha, coluna);
            
            if (!model.temJogadaValida()) {
                if (model.isFimDeJogo()) {
                    declararVencedor();
                    return;
                }
                
                String jogadorPassou = model.getJogadorAtual() == 1 ? "Preto" : "Branco";
                JOptionPane.showMessageDialog(view, "Jogador " + jogadorPassou + " não tem jogadas válidas e passa a vez.");
                model.mudarTurno();
            }

            if (model.isFimDeJogo()) {
                declararVencedor();
            }
        } else {
            view.setStatus("Jogada inválida! Tente novamente.");
        }
    }
    
    private void declararVencedor() {
        int pontuacaoPreto = model.getPontuacaoJogador1();
        int pontuacaoBranco = model.getPontuacaoJogador2();
        String mensagem;

        if (pontuacaoPreto > pontuacaoBranco) {
            mensagem = "Jogador Preto venceu! (" + pontuacaoPreto + " a " + pontuacaoBranco + ")";
        } else if (pontuacaoBranco > pontuacaoPreto) {
            mensagem = "Jogador Branco venceu! (" + pontuacaoBranco + " a " + pontuacaoPreto + ")";
        } else {
            mensagem = "O jogo empatou! (" + pontuacaoPreto + " a " + pontuacaoBranco + ")";
        }
        
        view.setStatus("Fim de Jogo.");
        view.mostrarFimDeJogo(mensagem);
    }
    
    class TabuleiroListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();
            int linha = Integer.parseInt(command.split(",")[0]);
            int coluna = Integer.parseInt(command.split(",")[1]);
            handleJogada(linha, coluna);
        }
    }

    public static void main(String[] args) {
        ReversiModel model = new ReversiModel();
        
        ReversiView view = new ReversiView(model);
        
        model.addObserver(view);
        
        new ReversiController(model, view);

        view.update();
    }
}