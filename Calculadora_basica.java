import java.util.Scanner;

public class Calculadora_basica {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int numero1, numero2, operacion;

        do {
            System.out.print("Ingrese el primer numero: ");
            numero1 = sc.nextInt();
            System.out.print("Ingrese el segundo numero: ");
            numero2 = sc.nextInt();

            do {
                System.out.println("\n--- MENÚ ---");
                System.out.println(" 1 sumar  ");
                System.out.println(" 2 restar  ");
                System.out.println(" 3 multiplicar  ");
                System.out.println(" 4 dividir  ");
                System.out.println(" 5 salir  ");
                System.out.print("Ingrese la operacion que desea realizar: ");
                operacion = sc.nextInt();
            } while (operacion < 1 || operacion > 5);

            switch (operacion) {
                case 1:
                    System.out.println("Resultado: " + (numero1 + numero2));
                    break;
                case 2:
                    System.out.println("Resultado: " + (numero1 - numero2));
                    break;
                case 3:
                    System.out.println("Resultado: " + (numero1 * numero2));
                    break;
                case 4:
                    if (numero2 != 0) {
                        System.out.println("Resultado: " + (numero1 / numero2));
                    } else {
                        System.out.println("Error: No se puede dividir por cero.");
                    }
                    break;
                case 5:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Operacion no valida");
            }
            
        } while (operacion != 5); 
        
        sc.close();
    }
}

