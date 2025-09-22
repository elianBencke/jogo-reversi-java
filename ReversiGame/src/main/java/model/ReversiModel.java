package model;

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

public class ReversiModel {

    private List<Observer> observers = new ArrayList<>();

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    private void notifyObservers() {
        for (Observer observer : observers) {
            observer.update();
        }
    }

    private static final int TAMANHO_TABULEIRO = 8;
    private int[][] tabuleiro;
    private int jogadorAtual; // 1 para Preto, -1 para Branco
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
                tabuleiro[i][j] = 0; 
            }
        }
        tabuleiro[3][3] = -1; 
        tabuleiro[3][4] = 1;  
        tabuleiro[4][3] = 1;  
        tabuleiro[4][4] = -1; 
        jogadorAtual = 1;
        
        notifyObservers(); // Notifica que o estado mudou
    }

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
        notifyObservers(); 
    }

    public int getJogadorAtual() {
        return jogadorAtual;
    }

    public int[][] getTabuleiro() {
        return tabuleiro;
    }

    public boolean isJogadaValida(int linha, int coluna) {
        if (linha < 0 || linha >= TAMANHO_TABULEIRO || coluna < 0 || coluna >= TAMANHO_TABULEIRO || tabuleiro[linha][coluna] != 0) {
            return false;
        }
        return !getPecasParaVirar(linha, coluna).isEmpty();
    }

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

    public boolean isFimDeJogo() {
        if (!temJogadaValida()) {
            mudarTurno();
            if (!temJogadaValida()) {
                mudarTurno(); 
                return true;
            }
            mudarTurno();
        }
        for (int i = 0; i < TAMANHO_TABULEIRO; i++) {
            for (int j = 0; j < TAMANHO_TABULEIRO; j++) {
                if (tabuleiro[i][j] == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public int getPontuacaoJogador1() {
        int cont = 0;
        for (int[] linha : tabuleiro) {
            for (int celula : linha) {
                if (celula == 1) cont++;
            }
        }
        return cont;
    }

    public int getPontuacaoJogador2() {
        int cont = 0;
        for (int[] linha : tabuleiro) {
            for (int celula : linha) {
                if (celula == -1) cont++;
            }
        }
        return cont;
    }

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