import java.util.Scanner;
public class Contador_de_numeros{
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Ingrese un numero: ");
        int numero = entrada.nextInt();
        int contador = 0;
        int num = numero;
        while (num != 0) {
            num /= 10;
            contador++;
        }
        System.out.println("El numero " + numero + " tiene " + contador + " digitos.");
        entrada.close();
}
}