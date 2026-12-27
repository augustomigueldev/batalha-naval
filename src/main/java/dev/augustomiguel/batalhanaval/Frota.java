package dev.augustomiguel.batalhanaval;

import java.util.Random;

public class Frota {
    public static void posicionar(char[][] tabuleiro) {

        int[] tamanhosNavios = {5, 4, 3, 3, 2};
        Random random = new Random();

        for (int tamanho : tamanhosNavios) {
            boolean horizontal = false;
            int linha = 0;
            int coluna = 0;
            boolean cabe = false;
            boolean livre = false;


            while (!cabe || !livre) {
                horizontal = random.nextBoolean();
                linha = random.nextInt(10);
                coluna = random.nextInt(10);

                if (horizontal) {
                    cabe = coluna + tamanho <= 10;
                } else {
                    cabe = linha + tamanho <= 10;
                }


                livre = cabe;
                if (cabe) {
                    for (int i = 0; i < tamanho; i++) {
                        char casa;
                        if (horizontal) {
                            casa = tabuleiro[linha][coluna + i];
                        } else {
                            casa = tabuleiro[linha + i][coluna];
                        }
                        if (casa != '~') {
                            livre = false;
                            break;
                        }
                    }
                }
            }

                for (int i = 0; i < tamanho; i++) {
                    if (horizontal) {
                        tabuleiro[linha][coluna + i] = 'N';
                    } else {
                        tabuleiro[linha + i][coluna] = 'N';
                    }
                }



                // imprime tamanho, horizontal, linha e coluna
                System.out.println("Tamanho: " + tamanho + " | Horizontal: " + horizontal + " | Linha: " + linha + " | Coluna: " + coluna + " | Cabe: " + cabe);
            }


        }

    }

