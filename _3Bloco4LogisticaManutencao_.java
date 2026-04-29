import java.util.Scanner;

public class _3Bloco4LogisticaManutencao_ {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int x=100;
        int y;
        do{
            System.out.println("Escreva a quantidade usada: ");
            y= scanner.nextInt();
            x=x-y;
        }while(x > 10);
        System.out.println("Acabou");
    }
}
