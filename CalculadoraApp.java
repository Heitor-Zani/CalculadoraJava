
import java.util.Scanner;
import java.util.InputMismatchException;

public class CalculadoraApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Double numUm;
        Double numDois;
        String operacao;
        boolean continuar = true;

        try {

            do {

                System.out.println("Digite o valor um:");
                numUm = scanner.nextDouble();

                System.out.println("Digite a operação (+, -, *, /):");
                operacao = scanner.next();

                System.out.println("Digite o valor dois:");
                numDois = scanner.nextDouble();

                System.out.println("Resultado: " +
                    realizarCalc(numUm, numDois, operacao));

                continuar = verfNovaOp(scanner);

            } while (continuar);

        } catch (InputMismatchException e) {

            System.out.println("Erro: digite um valor numérico válido!");

        } finally {

            scanner.close();

        }

    }

    public static boolean verfNovaOp(Scanner scanner) {

        System.out.println("Deseja realizar uma nova operação? (S/N):");

        return scanner.next().equalsIgnoreCase("S");

    }

    public static Double realizarCalc(
        Double numUm, Double numDois, String operacao) {

        Double respCalc = 0.0;

        switch (operacao) {

            case "+":
                respCalc = numUm + numDois;
                break;

            case "-":
                respCalc = numUm - numDois;
                break;

            case "*":
                respCalc = numUm * numDois;
                break;

            case "/":

                if (numDois != 0) {
                    respCalc = numUm / numDois;
                } else {
                    System.out.println("Erro: divisão por zero!");
                }

                break;

            default:
                System.out.println("Operação inválida!");
                break;

        }

        return respCalc;

    }

}
