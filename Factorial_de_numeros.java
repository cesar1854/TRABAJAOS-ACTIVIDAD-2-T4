import java.util.Scanner;
public class Factorial_de_numeros{
    static int  n;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      System.out.println( "Ingresa el numero ");
        n = sc.nextInt();
        if (n<0){
            System.out.println("No se puede calcular el factorial de un numero negativo");
    }
    else{
        calcular();
    }
    }

public static void calcular(){
   int f=1,i;
   for (i=1;i<=n;i++){
         f=f*i;
    }
    System.out.println("El factorial de " + n + " es: " + f);

}
}

