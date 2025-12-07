package br.com.alura.main;

import br.com.alura.modelo.Conversor;
import br.com.alura.modelo.ConversorDeMoedas;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        ConversorDeMoedas conversor = new ConversorDeMoedas();

        int resposta = 0;
        while(resposta != 7){


            System.out.println("********************************************************");
            System.out.println("Escolha a opção de moeda que deseja converter: \n");
            System.out.println("1) Dólar =>> Peso argentino");
            System.out.println("2) Peso argentino =>> Dólar");
            System.out.println("3) Dólar =>> Real brasileiro");
            System.out.println("4) Real brasileiro =>> Dólar");
            System.out.println("5) Dólar =>> Peso colombiano");
            System.out.println("6) Peso colombiano =>> Dólar");
            System.out.println("7) Sair \n");
            System.out.println("********************************************************");


            resposta = entrada.nextInt();

            if (resposta == 7) {
                System.out.println("Saindo...");
                break;
            }
            System.out.println("********************************************************");
            System.out.println("Digite o valor que deseja converter: ");

            Double valor = entrada.nextDouble();
            System.out.println("********************************************************");
            String moedaInicial = "";
            String moedaFinal = "";


            switch (resposta) {
                case 1:
                    moedaInicial = "USD"; moedaFinal = "ARS";
                    break;
                case 2:

                    moedaInicial = "ARS"; moedaFinal = "USD";
                    break;
                case 3:

                    moedaInicial = "USD"; moedaFinal = "BRL";
                    break;
                case 4:

                    moedaInicial = "BRL"; moedaFinal = "USD";
                    break;
                case 5:

                    moedaInicial = "USD"; moedaFinal = "COP";
                    break;
                case 6:
                    moedaInicial = "COP"; moedaFinal = "USD";
                    break;
                default:
                    System.out.println("Digite um valor válido");
                    break;
            }

            double taxa = conversor.converterMoedas(moedaInicial, moedaFinal);

            double convertido = valor * taxa;

            System.out.println(
                    "Valor: " + valor + " [" + moedaInicial + "] corresponde a " +
                            convertido + " [" + moedaFinal + "]"
            );

        }


    }
}
