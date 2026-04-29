import java.util.Scanner;

public class _4Bloco2SegurancaAcesso_ {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String x;
        do  {
            System.out.println("Escreva o prefixo do cracha: ");
            x= scanner.next();
            if(!x.equals("SENAI")) {
                System.out.println("Escreva novamente :");
            }else {
                System.out.println("Correto");
            }
        }while(!x.equals("SENAI"));
        System.out.println("Seja bem vindo, encerramos");
    }
}
