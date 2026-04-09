public class ComparacionNumeros {

            public static void main(String[] args) {

            int num1 = 5;
            int num2 = 10;
            int num3 = 15;
            int num4 = 20;

            int mayor = num1;
            int menor = num1;

            if (num2 > mayor) mayor = num2;
            if (num2 < menor) menor = num2;

            if (num3 > mayor) mayor = num3;
            if (num3 < menor) menor = num3;

            if (num4 > mayor) mayor = num4;
            if (num4 < menor) menor = num4;

            System.out.println("El número mayor es: " + mayor);
            System.out.println("El número menor es: " + menor);

        }

    }


