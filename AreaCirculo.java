import java.util.Scanner;
public class AreaCirculo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
final double PI = 3.1416;
double radio, resultado;
System.out.println("Calcular área de un circulo");
System.out.println("Ingrese el radio de su circulo");
radio=scanner.nextDouble();
resultado = PI * radio * radio;
System.out.println("El area del circulo es: "+resultado);
    }
}
