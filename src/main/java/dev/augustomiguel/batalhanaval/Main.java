package dev.augustomiguel.batalhanaval;

public class Main {
    public static void main(String[] args) {

        char[][] tabuleiro = new char[10][10];
        // System.out.println("Tamanho da tabuleiro: " + tabuleiro.length);

        // primeiro for aninhado, serve para os valores '~' todas as casas da matriz.
        for (int i = 0; i < tabuleiro.length; i++) {
            for (int j = 0; j < tabuleiro[i].length; j++) {
                tabuleiro[i][j] = '~';
            }
        }
        Frota.posicionar(tabuleiro);

        System.out.print("   ");
        for (int j = 0; j < tabuleiro[0].length; j++) {
            System.out.print((j + 1) + " ");
        }
        System.out.println();

        // Segundo for aninhado serve para imprimir em forma de tabela.
        for (int i = 0; i < tabuleiro.length; i++) {
            char letra = (char) ('A' + i);
            System.out.print(letra + "  ");
            for (int j = 0; j < tabuleiro[i].length; j++) {
                System.out.print(tabuleiro[i][j] + " ");
            }
            System.out.println();
        }


    }
}
