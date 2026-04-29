import java.util.Scanner;

public class _4Bloco4LogisticaManutencao_ {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int x;
        do{
            System.out.println("Qual a data do ultimo dia da manutenção: ");
            x= scanner.nextInt();
            if(x < 1|| x > 31) {
                System.out.println("Valido");
            }else {
                System.out.println("Repita o processo ");
            }
        }while(x < 1|| x >31);
        System.out.println("Valido");
    }
}
