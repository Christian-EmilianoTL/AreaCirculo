import java.util.Scanner;

public class AreaCirculo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double radio, area; 

        System.out.print("Escribe el radio del circulo: ");
        radio = sc.nextDouble();

        area = (3.1416 * radio) * radio;

        System.out.println("El area del circulo es: " + area);

    }
}

