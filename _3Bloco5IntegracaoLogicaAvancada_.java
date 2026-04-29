import java.util.Scanner;

public class _3Bloco5IntegracaoLogicaAvancada_ {
        public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);

            int cont = 0;
            int boas = 0;
            int refugos = 0;
            String resposta;

            do {
                System.out.print("Peça " + (cont + 1) + " está OK ou DEFEITO? ");
                resposta = scanner.nextLine();

                if (resposta.equalsIgnoreCase("OK")) {
                    boas++;
                    cont++;
                } else if (resposta.equalsIgnoreCase("DEFEITO")) {
                    refugos++;
                    cont++;
                } else {
                    System.out.println("Entrada inválida! Digite OK ou DEFEITO.");
                }

            } while (cont < 50);

            double porcentagemPerda = (refugos * 100.0) / 50;

            System.out.println("\n=== RELATÓRIO FINAL ===");
            System.out.println("Peças boas: " + boas);
            System.out.println("Peças com defeito (refugo): " + refugos);
            System.out.println("Porcentagem de perda: " + porcentagemPerda + "%");
        }
    }
