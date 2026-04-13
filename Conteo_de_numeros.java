import java.util.Scanner;
public class Conteo_de_numeros{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int mayoresacero = 0;
        int menoresacero=0;
        int igualesacero=0;
        System.out.println("Ingrese la cantidad de numeros a evaluar: ");
        int cantidad = sc.nextInt();
        for (int i=1; i<=cantidad; i++){
            System.out.println("Ingrese el numero "+i+": ");
            double numero = sc.nextDouble();
            if (numero > 0){
                mayoresacero++;
            } else if (numero < 0){
                menoresacero++;
            } else {
                igualesacero++;
           
            }
        }
        System.out.println("Numeros mayores a cero: " + mayoresacero);
        System.out.println("Numeros menores a cero: " + menoresacero);
        System.out.println("Numeros iguales a cero: " + igualesacero);

        sc.close();
    }
}
