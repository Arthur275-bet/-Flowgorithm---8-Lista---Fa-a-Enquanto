import java.util.Scanner;

public class _2Bloco3CalculosProducao_ {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int x;
        int soma=0;
        do{
            System.out.println("Escreva o consumo de kWh da maquina :");
            x= scanner.nextInt();
            soma+=x;
            System.out.println("Somando : "+soma);
        }while(soma < 500);
        System.out.println("O resultado do valor é"+soma );
    }
}
