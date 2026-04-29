import java.util.Scanner;

public class _Bloco2SegurancaAcesso_ {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            String y;
            do {
                System.out.println("Digite o nome de usuario: ");
                y = scanner.next();

                if (!y.equals("ADMIN")) {
                    System.out.println("Escreva novamente o nome de usuario");
                } else {
                    System.out.println("Seja Bem vindo");
                }

            } while (!y.equals("ADMIN"));

            System.out.println("Seja bem vindo admin");
        }
    }
