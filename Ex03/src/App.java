import java.util.Scanner;

public class App {

    public static double calcularIMC(double peso, double altura) {
        return peso / (altura * altura);
    }

    public static String classificarIMC(double imc) {
        if (imc < 18.5) {
            return "Abaixo do peso";

        } else if (imc < 25) {
            return "Peso normal";

        } else if (imc < 30) {
            return "Sobrepeso";

        } else if (imc < 35) {
            return "Obesidade classe I";

        } else  if (imc < 40) {
            return "Obesidade classe II";

        } else {
            return "Obesidade classe III";

        }
    }

    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite seu peso (kg): ");
        double peso = scanner.nextDouble();

        System.out.print("Digite sua altura (m): ");
        double altura = scanner.nextDouble();

        System.out.printf("Seu IMC é: %.2f%n", calcularIMC(peso, altura));
        System.out.println("Classificação: " + classificarIMC(calcularIMC(peso, altura)));

        scanner.close();
    }
}
