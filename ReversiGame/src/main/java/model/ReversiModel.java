package model;

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

public class ReversiModel {

    private static final int TAMANHO_TABULEIRO = 8;
    private int[][] tabuleiro;
    private int jogadorAtual; // 1 para Preto, -1 para Branco

    // Vetor para checar as 8 direções possíveis no tabuleiro
    private final int[][] direcoes = {
        {-1, 0}, {-1, 1}, {0, 1}, {1, 1},
        {1, 0}, {1, -1}, {0, -1}, {-1, -1}
    };

    public ReversiModel() {
        tabuleiro = new int[TAMANHO_TABULEIRO][TAMANHO_TABULEIRO];
        reiniciarJogo();
    }

    public void reiniciarJogo() {
        for (int i = 0; i < TAMANHO_TABULEIRO; i++) {
            for (int j = 0; j < TAMANHO_TABULEIRO; j++) {
                tabuleiro[i][j] = 0; // 0 representa uma casa vazia
            }
        }
        // Posições iniciais padrão do Reversi
        tabuleiro[3][3] = -1; // Branco
        tabuleiro[3][4] = 1;  // Preto
        tabuleiro[4][3] = 1;  // Preto
        tabuleiro[4][4] = -1; // Branco
        jogadorAtual = 1; // Jogador 1 (Preto) sempre começa
    }

    public int getJogadorAtual() {
        return jogadorAtual;
    }

    public int[][] getTabuleiro() {
        return tabuleiro;
    }

    /**
     * Verifica se uma jogada é válida para o jogador atual.
     * Uma jogada é válida se a célula está vazia e se vira pelo menos uma peça do oponente.
     */
    public boolean isJogadaValida(int linha, int coluna) {
        if (linha < 0 || linha >= TAMANHO_TABULEIRO || coluna < 0 || coluna >= TAMANHO_TABULEIRO || tabuleiro[linha][coluna] != 0) {
            return false;
        }
        // Verifica se a jogada vira alguma peça em qualquer uma das 8 direções
        return !getPecasParaVirar(linha, coluna).isEmpty();
    }

    /**
     * Efetua a jogada, colocando a peça e virando as peças do oponente.
     */
    public void fazerJogada(int linha, int coluna) {
        List<Point> pecasParaVirar = getPecasParaVirar(linha, coluna);
        if (!pecasParaVirar.isEmpty()) {
            tabuleiro[linha][coluna] = jogadorAtual;
            for (Point p : pecasParaVirar) {
                tabuleiro[p.x][p.y] = jogadorAtual;
            }
            mudarTurno();
        }
    }
    
    public void mudarTurno() {
        jogadorAtual *= -1;
    }

    /**
     * Verifica se o jogador atual possui alguma jogada válida no tabuleiro.
     */
    public boolean temJogadaValida() {
        for (int i = 0; i < TAMANHO_TABULEIRO; i++) {
            for (int j = 0; j < TAMANHO_TABULEIRO; j++) {
                if (isJogadaValida(i, j)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Verifica o fim do jogo. O jogo acaba se o tabuleiro está cheio
     * ou se nenhum dos jogadores tem uma jogada válida.
     */
    public boolean isFimDeJogo() {
        // Se um jogador não tem jogada, e o outro também não, o jogo acaba.
        if (!temJogadaValida()) {
            mudarTurno();
            if (!temJogadaValida()) {
                mudarTurno(); // Volta para o jogador original
                return true;
            }
            mudarTurno(); // Volta para o jogador original
        }
        // Verifica se o tabuleiro está cheio
        for (int i = 0; i < TAMANHO_TABULEIRO; i++) {
            for (int j = 0; j < TAMANHO_TABULEIRO; j++) {
                if (tabuleiro[i][j] == 0) {
                    return false; // Ainda tem espaço vazio
                }
            }
        }
        return true; // Tabuleiro cheio
    }

    public int getPontuacaoJogador1() { // Preto
        int cont = 0;
        for (int i = 0; i < TAMANHO_TABULEIRO; i++) {
            for (int j = 0; j < TAMANHO_TABULEIRO; j++) {
                if (tabuleiro[i][j] == 1) cont++;
            }
        }
        return cont;
    }

    public int getPontuacaoJogador2() { // Branco
        int cont = 0;
        for (int i = 0; i < TAMANHO_TABULEIRO; i++) {
            for (int j = 0; j < TAMANHO_TABULEIRO; j++) {
                if (tabuleiro[i][j] == -1) cont++;
            }
        }
        return cont;
    }

    /**
     * Retorna uma lista de coordenadas (Point) das peças que devem ser viradas
     * se o jogador atual jogar na (linha, coluna).
     */
    private List<Point> getPecasParaVirar(int linha, int coluna) {
        List<Point> pecasAVirar = new ArrayList<>();
        if (tabuleiro[linha][coluna] != 0) {
            return pecasAVirar;
        }

        int oponente = -jogadorAtual;

        for (int[] dir : direcoes) {
            int dx = dir[0];
            int dy = dir[1];
            int x = linha + dx;
            int y = coluna + dy;
            List<Point> linhaParaVirar = new ArrayList<>();

            while (x >= 0 && x < TAMANHO_TABULEIRO && y >= 0 && y < TAMANHO_TABULEIRO) {
                if (tabuleiro[x][y] == oponente) {
                    linhaParaVirar.add(new Point(x, y));
                } else if (tabuleiro[x][y] == jogadorAtual) {
                    pecasAVirar.addAll(linhaParaVirar);
                    break;
                } else {
                    break;
                }
                x += dx;
                y += dy;
            }
        }
        return pecasAVirar;
    }
}