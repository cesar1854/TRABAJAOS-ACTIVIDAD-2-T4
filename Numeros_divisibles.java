
public class Numeros_divisibles {
    public static void main(String[] args) {
        System.out.println("Números entre 1 y 100 divisibles por 3 y 5:");

        for (int contador = 1; contador <= 100; contador++) {
            if (contador % 3 == 0 && contador % 5 == 0) {
                System.out.println(contador);
            }
        }
    }
}