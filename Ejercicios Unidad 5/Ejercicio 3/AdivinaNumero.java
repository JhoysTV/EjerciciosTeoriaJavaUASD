import java.util.Scanner;
import java.lang.Math.*;

public class AdivinaNumero
{
	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Ingrese un numero o la palabra ayuda: ");
		String entrada = input.next();
		
		if(entrada.equals("ayuda"))
		{
			String mensaje = "En este ejercicio, creara una clase, que acepte un argumento en la linea de comando, dicho argumento debera ser un numero entre 1 a 5. El programa generara al azar un número entre 1 a 5 en la clase y comparara el valor del parametro pasado con el generado al azar por el programa";
			
			System.out.println(mensaje);
		}
		else
		{
			double randomNum = ((int)(Math.random()*5)+1);
			
			while(Double.parseDouble(entrada) != randomNum)
			{
				randomNum = ((int)(Math.random()*5)+1);
				
				while((Integer.parseInt(entrada) < 1) || (Integer.parseInt(entrada) > 5))
				{
					System.out.println("Usted ha ingresado un valor invalido. Ingrese un valor entre 1 y 5");
					entrada = input.next();
				}
				
				System.out.println("Valor ingresado: " + entrada);
				System.out.println("Numero aleatorio: " + randomNum);
				System.out.println("Lo sentimos, usted no ha adivinado el numero. Por favor intentelo otra vez.");
				entrada = input.next();
				
				if(randomNum == Double.parseDouble(entrada))
				{
					System.out.println("Has adivinado el numero!!. Felicidades !!");
				}
			}
			
		}
	}
} 