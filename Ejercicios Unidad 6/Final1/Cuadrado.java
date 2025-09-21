import java.lang.*;
import java.util.Scanner;

public class Cuadrado {
    int cuadrado;
    
    public void Cuadrado1 (){
        Scanner sc = new Scanner(System.in);
        //int cuadrado;
        System.out.print("Introduce un numero (Termina con 0): ");
        int numero = sc.nextInt();
        
        while (numero>0){
            cuadrado = numero * numero;
            System.out.println("El Cuadrado de " + numero + "es "+ cuadrado);
            System.out.println("Introduce otro numero ");
            numero = sc.nextInt();
        }
    }
}
