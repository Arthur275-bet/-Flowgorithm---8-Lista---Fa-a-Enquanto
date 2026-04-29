import java.util.Scanner;

public class _2Bloco2SegurançaAcesso_ {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int x;
        do{
            System.out.println("Escreva a senha:  ");
            x= scanner.nextInt();
            if(x ==1234) {
                System.out.println("parabens seja bem vindo: ");
            }else {
                System.out.println("Escreva sua senha novamente");
            }
        }while(x!=1234);
        System.out.println("Olá, Seja bem vindo");
    }
}
