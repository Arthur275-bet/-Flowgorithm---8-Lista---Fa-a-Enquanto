import java.util.Scanner;

public class _3Bloco2SegurançaAcesso_ {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int x=0;
        int y=1;
        int u;
        do{
            System.out.println("Digite um botão= ");
            u= scanner.nextInt();
            if(u==x) {
                System.out.println("OK");
                System.out.println("Operação normal");
            }else {
                System.out.println("Emergencia");
            }
        }while(u!=y);
        System.out.println("Encerrar ");
    }
}
