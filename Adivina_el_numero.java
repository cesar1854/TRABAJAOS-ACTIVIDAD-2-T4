import java.util.Random;
import java.util.Scanner;

public class Adivina_el_numero{
    public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);
    Random random = new Random();

    int numeroaleatorio = random.nextInt(100) + 1;
    int intentos = 0;
    int intentorealizado = 0;
    do {
        System.out.print("Adivina el número entre 1 y 100: ");
        intentos = entrada.nextInt();
        intentorealizado++;


        if (intentos < numeroaleatorio) {
            System.out.println("Demasiado bajo. Cambia el numero.");
        } else if (intentos > numeroaleatorio) {
            System.out.println("Demasiado alto. Cambia el numero.");
        } else {
            System.out.println("¡Felicidades! Has adivinado el número en " + intentorealizado + " intentos.");
        }
    } while (intentorealizado != numeroaleatorio);

entrada.close();

}
}