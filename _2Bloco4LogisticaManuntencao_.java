import java.util.Scanner;

public class _2Bloco4LogisticaManuntencao_ {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int x;
        int soma=1;
        do{
            System.out.println("Escreva a hora : ");
            x= scanner.nextInt();
            soma+=x;
            soma++;
        }while(soma <= 20);
        System.out.println("Atingiu o limite ");
    }
}
