package be.itlg.labo02;

import java.util.Scanner;

public class Ex02Mesures {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Pression (bar) : ");
        double bar = scanner.nextDouble();
        double psi = bar * 14.5037738;
        System.out.printf("%.2f bar = %.2f psi%n", bar, psi);

        System.out.print("Température (°C) : ");
        double celsius = scanner.nextDouble();
        double fahrenheit = celsius * 9.0 / 5.0 + 32.0;
        double kelvin = celsius + 273.15;
        System.out.printf("%.2f °C = %.2f °F = %.2f K%n", celsius, fahrenheit, kelvin);

        scanner.close();
    }
}