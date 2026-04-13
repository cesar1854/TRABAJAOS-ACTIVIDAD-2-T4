import java.util.Scanner;

public class Vocales_o_constantes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char letra;
        String entrada;

        do {
            System.out.print(" ingtrsa la letra o el espacio segun se lo deseado. ");
            entrada = sc.nextLine(); 

            if (entrada.isEmpty() || entrada.equals(" ")) {
                break;
            }

            letra = entrada.toLowerCase().charAt(0);

            
            if (Character.isLetter(letra)) {
                if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u') {
                    System.out.println("La letra '" + letra + "' es vocal.");
                } else {
                    System.out.println("La letra '" + letra + "' es constante.");
                }
            } 
            } while (true); 

        System.out.println("Programa terminado.");
        sc.close();
    }
}
