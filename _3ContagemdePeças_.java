import java.util.Scanner;

public class _3ContagemdePeças_ {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int sensor=0;
        do{
            System.out.println(sensor);
            sensor++;
        }while(sensor <= 50);
        System.out.println("Total final" +sensor+"Peças");
    }
}
