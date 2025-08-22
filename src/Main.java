import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese un numero entero");
        int num = scanner.nextInt();
        if (num % 2 == 0 && num > 1) {
            System.out.println("El numero es par ");
        } else {
            System.out.println("El numero no es par ");
        }

        int nume = scanner.nextInt();
        if (nume % 2 == 0 && nume > 2) {
            System.out.println("El numero no es primo ");
        } else {
            System.out.println("El numero es primo ");
        }
        int factorial= 7;
        long respuesta= 1;
        for (int i=1; i<=factorial; i++){
            respuesta=respuesta*i;
        }
        System.out.println(respuesta);

    }


}
