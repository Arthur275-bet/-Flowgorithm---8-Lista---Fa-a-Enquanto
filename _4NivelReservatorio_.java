import java.util.Scanner;

public class _4NivelReservatorio_ {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numero;
        do{
            System.out.println("Escreva o nivel do tank ");
            System.out.println("0 a 100% =  ");
            numero= scanner.nextInt();

        }while(numero >= 80);
        System.out.println("Enchendo...");
    }
}
