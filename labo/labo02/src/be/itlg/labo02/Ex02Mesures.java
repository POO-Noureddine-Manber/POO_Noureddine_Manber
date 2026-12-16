package be.itlg.labo02;
import java.util.Scanner;

public class Ex02Mesures {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduisez la Pression en (Bar) : ");
        double pressBar = sc.nextDouble();
        double psi = pressBar * 14.5037738;
       // System.out.printf("%.2f bar = %.2f psi%n", pressBar, psi);
        System.out.println(String.format("%.2f bar = %.2f psi", pressBar, psi));

        System.out.print("Introduisez la Température en (°C) : ");
        double TempCelsius = sc.nextDouble();
        double fahrenheit = TempCelsius * 9.0 / 5.0 + 32.0;
        double kelvin = TempCelsius + 273.15;
        //System.out.printf("%.2f °C = %.2f °F = %.2f K%n", TempCelsius, fahrenheit, kelvin);
        System.out.println(String.format("%.2f °C = %.2f °F = %.2f K", TempCelsius, fahrenheit, kelvin));

        sc.close();
    }
}