import java.util.Scanner;

public class _4Bloco3CauculosProducao_ {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int x,y,u;
        int cont=0;
        do{
            System.out.println("== Escreva a maquina ==");
            System.out.println("Escreva o tempo total da maquina ligada :");
            x= scanner.nextInt();
            System.out.println("Escreva o tempo produzindo :" );
            y= scanner.nextInt();
            u= x/y;
            System.out.println("A disponibilidade : " +u);
            cont += cont;
            cont++;
        }while(cont <=3);
        System.out.println("Encerramos o processo");
    }
}
