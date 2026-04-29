import java.util.Scanner;

public class _5UmidadeDoAr_ {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int umidade;
        do{
            System.out.println("Escreva a temperatura da umidade ");
            umidade= scanner.nextInt();


        }while(umidade>=40&& umidade <=60);
        System.out.println("Ambiente inadequadro ");
    }
}
