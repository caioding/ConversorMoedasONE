package org.example;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class ConversorMoedas {
    private static final String API_KEY = "";
    private static final String API_URL = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        while (true) {
            System.out.println("**********");
            System.out.println("Seja bem-vindo/a ao Conversor de Moeda =]");
            System.out.println();
            System.out.println("1) Dólar =>> Peso argentino");
            System.out.println("2) Peso argentino =>> Dólar");
            System.out.println("3) Dólar =>> Real brasileiro");
            System.out.println("4) Real brasileiro =>> Dólar");
            System.out.println("5) Dólar =>> Peso colombiano");
            System.out.println("6) Peso colombiano =>> Dólar");
            System.out.println("7) Sair");
            System.out.println();
            System.out.print("Escolha uma opção válida: ");
            opcao = scanner.nextInt();

            if (opcao == 7) {
                System.out.println("Saindo...");
                break;
            }

            System.out.print("Informe o valor: ");
            double valor = scanner.nextDouble();
            double resultado = 0;

            try {
                switch (opcao) {
                    case 1: // USD -> ARS
                        resultado = valor * getRate("USD", "ARS");
                        System.out.printf("US$ %.2f = ARS %.2f\n", valor, resultado);
                        break;
                    case 2: // ARS -> USD
                        resultado = valor / getRate("USD", "ARS");
                        System.out.printf("ARS %.2f = US$ %.2f\n", valor, resultado);
                        break;
                    case 3: // USD -> BRL
                        resultado = valor * getRate("USD", "BRL");
                        System.out.printf("US$ %.2f = R$ %.2f\n", valor, resultado);
                        break;
                    case 4: // BRL -> USD
                        resultado = valor / getRate("USD", "BRL");
                        System.out.printf("R$ %.2f = US$ %.2f\n", valor, resultado);
                        break;
                    case 5: // USD -> COP
                        resultado = valor * getRate("USD", "COP");
                        System.out.printf("US$ %.2f = COP %.2f\n", valor, resultado);
                        break;
                    case 6: // COP -> USD
                        resultado = valor / getRate("USD", "COP");
                        System.out.printf("COP %.2f = US$ %.2f\n", valor, resultado);
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            } catch (Exception e) {
                System.out.println("Erro ao obter taxa de câmbio: " + e.getMessage());
            }
            System.out.println();
        }
        scanner.close();
    }

    private static double getRate(String base, String target) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_URL + base))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        Gson gson = new Gson();
        JsonObject json = gson.fromJson(response.body(), JsonObject.class);

        if (!json.get("result").getAsString().equals("success")) {
            throw new Exception("API error: " + json.get("error-type").getAsString());
        }

        JsonObject rates = json.getAsJsonObject("conversion_rates");
        return rates.get(target).getAsDouble();
    }
}