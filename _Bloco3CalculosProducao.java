import java.util.Scanner;

public class _Bloco3CalculosProducao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int totalPecas = 0;
        int turno = 1;

        System.out.println("=== Cálculo de Média de Produção ===");
        System.out.println("Digite a quantidade de peças produzidas em 5 turnos:\n");

        do {
            System.out.print("Turno " + turno + ": ");
            int pecas = scanner.nextInt();
            totalPecas += pecas;
            turno++;
        } while (turno <= 5);

        double media = (double) totalPecas / 5;

        System.out.println("\n=== Resultado ===");
        System.out.println("Total de peças produzidas: " + totalPecas);
        System.out.printf("Média de produção por turno: %.2f peças%n", media);

        scanner.close();
    }}