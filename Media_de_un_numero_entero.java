import java.util.Scanner;
public class Media_de_un_numero_entero{
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int numero;
       int suma = 0;
       int contador = 0;
System.out.print("Introduce los numeros positvos o negativos para dar por terminada la secuencia: ");


while(true){
    System.out.print("escriba el numero: ");
    numero = sc.nextInt();

    if(numero < 0){
        break;
       
    }
    suma = suma + numero;
    contador++;

}
if(contador > 0){
    int media = suma / contador;
    System.out.println("La media de los numeros introducidos es: " + media);
    }else{
        System.out.println("No se han introducido numeros positivos.");
    }
    sc.close();
    }
  
}
