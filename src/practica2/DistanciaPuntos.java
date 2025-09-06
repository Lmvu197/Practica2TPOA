package practica2;
import java.util.Scanner;
public class DistanciaPuntos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		Scanner scan = new Scanner(System.in);

        System.out.print("Ingrese x1: ");
        double x1 = scan.nextDouble();
        System.out.print("Ingrese y1: ");
        double y1 = scan.nextDouble();

        System.out.print("Ingrese x2: ");
        double x2 = scan.nextDouble();
        System.out.print("Ingrese y2: ");
        double y2 = scan.nextDouble();

        System.out.print("Ingrese x3: ");
        double x3 = scan.nextDouble();
        System.out.print("Ingrese y3: ");
        double y3 = scan.nextDouble();

        double lado1 = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        double lado2 = Math.sqrt(Math.pow(x3 - x2, 2) + Math.pow(y3 - y2, 2));
        double lado3 = Math.sqrt(Math.pow(x1 - x3, 2) + Math.pow(y1 - y3, 2));

        System.out.printf("Lado 1: %.2f\n", lado1);
        System.out.printf("Lado 2: %.2f\n", lado2);
        System.out.printf("Lado 3: %.2f\n", lado3);

        if (lado1 == lado2 && lado2 == lado3) {
            System.out.println("El triangulo es Equilatero.");
        } else if (lado1 == lado2 || lado2 == lado3 || lado1 == lado3) {
            System.out.println("El triangulo es Isosceles.");
        } else {
            System.out.println("El triangulo es Escaleno.");
        }
	}

}
