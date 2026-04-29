import java.util.Scanner;

public class _CalibraçãodePressão_ {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numero;
        do{
            System.out.println("Escreva a pressão ");
            numero= scanner.nextInt();
        }while(numero >=10);
        System.out.println("Fim");
    }
}
