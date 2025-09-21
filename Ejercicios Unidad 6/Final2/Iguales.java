//Pedir dos números y decir si son iguales o no

import java.util.Scanner;

public class Iguales{
	
    public static void main(String[] args) {
		
        Scanner teclado=new Scanner(System.in);
        int n1;
		int n2;
		
	System.out.print("Introduce un numero: ");
	n1=teclado.nextInt();
	
	System.out.print("Introduce otro numero: ");
	n2=teclado.nextInt();
	
	if(n1==n2)
            System.out.println("Son iguales");
	else
            System.out.println("No son iguales");
    }
}