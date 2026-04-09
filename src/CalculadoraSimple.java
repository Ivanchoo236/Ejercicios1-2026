import java.util.Scanner;

public class CalculadoraSimple {

        public static void main(String[] args) {

            Scanner teclado = new Scanner(System.in);

            double num1, num2, resultado;
            int opcion;

            System.out.println("Ingrese el primer número:");
            num1 = teclado.nextDouble();

            System.out.println("Ingrese el segundo número:");
            num2 = teclado.nextDouble();

            System.out.println("Elija una operación:");
            System.out.println("1 - Suma");
            System.out.println("2 - Resta");
            System.out.println("3 - Multiplicación");
            System.out.println("4 - División");

            opcion = teclado.nextInt();

            if (opcion == 1) {
                resultado = num1 + num2;
                System.out.println("Resultado: " + resultado);
            }

            else if (opcion == 2) {
                resultado = num1 - num2;
                System.out.println("Resultado: " + resultado);
            }

            else if (opcion == 3) {
                resultado = num1 * num2;
                System.out.println("Resultado: " + resultado);
            }

            else if (opcion == 4) {
                resultado = num1 / num2;
                System.out.println("Resultado: " + resultado);
            }

            else {
                System.out.println("Opción incorrecta");
            }

        }
}


