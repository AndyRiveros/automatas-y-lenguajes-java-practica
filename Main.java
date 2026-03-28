import java.util.Random;

public class Main {
      public static void main(String[] args) {
                Random random = new Random();
                int[] numeros = new int[500];
                long suma = 0;

          for (int i = 0; i < 500; i++) {
                        numeros[i] = random.nextInt(991) + 10;
                        suma += numeros[i];
          }

          double promedio = (double) suma / 500;

          System.out.println("=== Resultados ===");
                System.out.println("Cantidad de numeros generados: 500");
                System.out.println("Suma total: " + suma);
                System.out.printf("Promedio: %.2f%n", promedio);
      }
}
