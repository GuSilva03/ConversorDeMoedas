package org.example;

import com.google.gson.Gson;
import modules.ApiResponse;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;
import java.util.Scanner;


public class Conversor {
    static String API_KEY = System.getenv("API_CONVERSOR");
    private static final String API_URL = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/USD";

    public static void main(String[] args) {

        Scanner scann = new Scanner(System.in);
        try {
            System.out.println("Buscando taxas...");
            Map<String, Double> taxas = getTaxaCambio();
            System.out.println("Taxas carregadas.\n");

            String menu = """
                    ----- Menu do Conversor -----
                    1 - Dólar Americano (USD) => Real Brasileiro (BRL)
                    2 - Real Brasileiro (BRL) => Dólar Americano (USD)
                    3 - Dólar Americano (USD) => Euro (EUR)
                    4 - Euro (EUR) => Dólar Americano (USD)
                    5 - Dólar Americano (USD) => Libra Esterlina (GBP)
                    6 - Libra Esterlina (GBP) => Dólar Americano (USD)
                    7 - Sair""";
            while (true){
                System.out.println(menu);
                System.out.println("Escolha uma das opções: ");
                int opcao = scann.nextInt();

                if (opcao == 7 ){
                    System.out.println("Saindo...");
                    break;
                }
                System.out.println("Digite o valor que deseja converter: ");
                double valor = scann.nextDouble();
                realizarConversao(opcao, valor, taxas);
            }
        }catch (Exception e){
            System.err.println("Ocorreu um erro: " + e.getMessage());
        }finally {
            scann.close();
            System.out.println("\nPrograma finalizado. Adeus!");
        }
    }

    public static Map<String, Double> getTaxaCambio() {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL)).build();
        HttpResponse<String> response = null;
        try {
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 200) {
                Gson gson = new Gson();
                ApiResponse apiResponse = gson.fromJson(response.body(), ApiResponse.class);
                return apiResponse.getConversion_rates();
            }else {
                throw new RuntimeException("Falha ao buscar taxas. Código de erro: " + response.statusCode());
            }
        } catch (InterruptedException | IOException e) {
            throw new RuntimeException("Não foi possível conectar à API: " + e.getMessage());
        }
    }
    public static void realizarConversao(int opcao, double valor, Map<String, Double> taxas) {
        double taxaOrigem, taxaDestino;
        String moedaOrigem, moedaDestino;
        switch (opcao) {
            case 1:
                moedaOrigem = "USD";
                moedaDestino = "BRL";
                taxaDestino = taxas.get(moedaDestino);
                System.out.printf("%.2f %s equivalem a %.2f %s\n\n", valor, moedaOrigem, (valor * taxaDestino), moedaDestino);
                break;
            case 2: // BRL -> USD
                moedaOrigem = "BRL";
                moedaDestino = "USD";
                taxaOrigem = taxas.get(moedaOrigem);
                System.out.printf("%.2f %s equivalem a %.2f %s\n\n", valor, moedaOrigem, (valor / taxaOrigem), moedaDestino);
                break;
            case 3:
                moedaOrigem = "USD";
                moedaDestino = "EUR";
                taxaDestino = taxas.get(moedaDestino);
                System.out.printf("%.2f %s equivalem a %.2f %s\n\n", valor, moedaOrigem, (valor * taxaDestino), moedaDestino);
                break;
            case 4:
                moedaOrigem = "EUR";
                moedaDestino = "USD";
                taxaOrigem = taxas.get(moedaOrigem);
                System.out.printf("%.2f %s equivalem a %.2f %s\n\n", valor, moedaOrigem, (valor / taxaOrigem), moedaDestino);
                break;
            case 5:
                moedaOrigem = "USD";
                moedaDestino = "GBP";
                taxaDestino = taxas.get(moedaDestino);
                System.out.printf("%.2f %s equivalem a %.2f %s\n\n", valor, moedaOrigem, (valor * taxaDestino), moedaDestino);
                break;
            case 6:
                moedaOrigem = "GBP";
                moedaDestino = "USD";
                taxaOrigem = taxas.get(moedaOrigem);
                System.out.printf("%.2f %s equivalem a %.2f %s\n\n", valor, moedaOrigem, (valor / taxaOrigem), moedaDestino);
                break;
            default:
                System.out.println("Opção inválida. Tente novamente.\n");
        }
    }
}