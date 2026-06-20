package main;

import hash.Hash;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Forneça o nome do arquivo TXT de entrada");
            return;
        }

        String fileName = args[0];

        try (Scanner scanner = new Scanner(new File(fileName))){
            int qtdTestes = scanner.nextInt();

            for (int j = 0; j < qtdTestes; j++){
                Hash<Character, Integer> palavra1 = new Hash<>();
                int qtdLetras = scanner.nextInt();
                for(int i = 0; i < qtdLetras; i++){
                    char letra = scanner.next().charAt(0);
                    int qtd = 0;
                    if(palavra1.existe(letra)){
                        qtd = palavra1.recupera(letra);
                    }

                    palavra1.insere(letra,qtd+1);
                }
                boolean eAnagrama = true;
                for(int i = 0; i < qtdLetras; i++){
                    char letra = scanner.next().charAt(0);
                    if(palavra1.existe(letra)){
                        int qtd = palavra1.recupera(letra);
                        if(qtd > 0)
                            palavra1.insere(letra,qtd-1);
                        else
                            eAnagrama = false;
                    }

                    else
                        eAnagrama = false;
                }
                if(eAnagrama){
                    System.out.println("S");
                }

                else
                    System.out.println("N");
            }



        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo: " + e.getMessage());
        }
    }
}
