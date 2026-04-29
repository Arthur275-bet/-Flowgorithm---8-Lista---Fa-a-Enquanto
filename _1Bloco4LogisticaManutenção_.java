import java.util.Scanner;

public class _1Bloco4LogisticaManutenção_ {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int x;
        int soma=1;
        do{
            System.out.println("==Coloque a caixa no veiculo==");
            System.out.println("Insira o peso da caixa :");
            x= scanner.nextInt();
            soma+=x;
            soma++;
        }while(soma<=1000);
        System.out.println("Limite atingido");
    }
}
