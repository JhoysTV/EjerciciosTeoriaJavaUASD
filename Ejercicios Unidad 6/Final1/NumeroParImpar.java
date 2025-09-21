import java.util.Scanner;

public class NumeroParImpar
{
    public void NumeroParImpar1 (){
        int numero;
        Scanner teclado = new Scanner( System.in );

        System.out.printf( "Introduzca un nnmero entero: " );
        numero = teclado.nextInt();

        if ( numero % 2 == 0 )
        {
            System.out.printf( "ES PAR" );
        }
        else
        {
            System.out.printf( "ES IMPAR" );
        }
    }
}
