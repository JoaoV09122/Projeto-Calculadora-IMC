import java.util.InputMismatchException;
import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String continuar = "s";

        while (continuar.equalsIgnoreCase("s")) {

            try {


                System.out.println("Calculadora Simples !!!!");
                System.out.println("------------------------------");
                System.out.println("Digite um numero: ");
                int num1 = input.nextInt();
                System.out.println("Digite outro numero: ");
                int num2 = input.nextInt();
                System.out.println("Escolha a operação: +, -, *, /");
                String operacao = input.next();


                if (operacao.equals("+")) {
                    System.out.println("Resultado: " + (num1 + num2));
                } else if (operacao.equals("-")) {
                    System.out.println("Resultado: " + (num1 - num2));
                } else if (operacao.equals("*")) {
                    System.out.println("Resultado: " + (num1 * num2));
                } else if (operacao.equals("/")) {

                    if (num2 == 0) {
                        System.out.println("Não é possível dividir por zero!");
                    } else {
                        System.out.println("Resultado: " + ((double) num1 / num2));
                    }
                } else {
                    System.out.println("Operação inválida!");
                }

            }catch(InputMismatchException e){
                System.out.println("Erro ! Digite apenas números !");
                input.nextLine(); // Limpa o buffer do scanner
            }
            System.out.println("Deseja continuar? (s/n)");
            continuar = input.next();
            if (continuar.equalsIgnoreCase("n")) {
                break;
            }
        }
        System.out.println("Programa encerrado.");
        input.close();
    }
}
