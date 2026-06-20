/**
 *
 * O desafio é criar um programa que receba uma temperatura em Fahrenheit e converta para Celsius
 *
 * Regras:
 * 1. criar constantes que recebam as partes do cálculo de Fahrenheit para Celsius
 * 2. criar variável que receba o valor em Fahrenheit
 * 3. criar variável que receba o valor da conversão para Celsius
 * 4. printar o resultado na tela
 *
 */

public class Temperatura {

    // método que irá executar o programa
    public static void main (String[] args){

        // constantes utilizadas no cálculo de conversão
        final int PRIMEIRAPARTECALCULO = 32;
        final double SEGUNDAPARTECALCULO = 5/9.0;

        // variável que recebe o valor em Fahrenheit
        double temperaturaFahrenheit = 240;

        // variável que recebe o cálculo de Fahrenheit para Celsius
        double temperaturaCelsius = (temperaturaFahrenheit - PRIMEIRAPARTECALCULO) * SEGUNDAPARTECALCULO;

        // Na sáida do programa, printa uma String + o valor que temperaturaCelsius recebeu
        System.out.println("Temperatura em Celsius: " + temperaturaCelsius + "Cº");



    }

}
