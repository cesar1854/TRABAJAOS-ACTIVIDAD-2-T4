import java.util.Scanner;
public class Contador_De_la_letra_a{
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa la palabra : ");
        String palabra = sc.nextLine();

        int contador = 0;

        for (int i = 0; i < palabra.length(); i++) {
            
            if (palabra.charAt(i) == 'a') {
                contador++;
            }
        }

        System.out.println("La letra 'a' aparece " + contador + " veces.");
        
        sc.close();
    }

}

