import java.util.Scanner;

public class IMC {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Digite seu peso (kg): ");
        double peso = input.nextDouble();
        System.out.print("Digite sua altura(cm): ");
        double altura = input.nextDouble();

        double imc = (peso / (altura * altura)) * 10000;

        System.out.println("Seu IMC é: " + imc);

        if (imc < 18.5){
            System.out.println("Você está abaixo do peso ideal!");
        } else if (imc > 18.5 && imc < 24.9) {
            System.out.println("Voce está no peso ideal");
        } else if (imc > 24.9 && imc < 29.9 ) {
            System.out.println("Você está com sobrepeso!");
        } else if (imc > 29.9 && imc < 34.9) {
            System.out.println("Você está com obesidade grau 1!");
        } else if (imc > 34.9 && imc < 39.9) {
            System.out.println("Você está com obesidade grau 2!");
        } else if (imc > 39.9) {
            System.out.println("Você está com obesidade grau 3!");

        }


    }
}
