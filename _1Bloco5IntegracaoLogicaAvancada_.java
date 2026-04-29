import java.util.Scanner;

public class _1Bloco5IntegracaoLogicaAvancada_ {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int lance=50;
        int x ;
        do{
            System.out.println("Escreva um lance ");
            x= scanner.nextInt();
        }while(x <=lance);
        System.out.println("Lance feito");
    }
}
