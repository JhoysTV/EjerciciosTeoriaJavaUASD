//Pedir dos números y decir si uno es múltiplo del otro.
import java.io.*;

class Entrada {
     static String inicializar() {
         String buzon = "";
         InputStreamReader flujo = new InputStreamReader(System.in);
         BufferedReader teclado = new BufferedReader(flujo);
         try {
              buzon = teclado.readLine();
         } catch (Exception e) {
              System.out.append("Entrada incorrecta)");
         }
         return buzon;
     }

     static int entero() {
         int valor = Integer.parseInt(inicializar());
         return valor;
     }

     static double real() {
         double valor = Double.parseDouble(inicializar());
         return valor;
     }

     static String cadena() {
         String valor = inicializar();
         return valor;
     }

     static char caracter() {
         String valor = inicializar();
         return valor.charAt(0);
     }
}

class Multiplo {
     public static void main(String[] args) {
         int numero1, numero2;
         // Introducir por pantalla un numero
         System.out.println("Introduce un numero entero:");
         numero1 = Entrada.entero();
         System.out.println("Introduce otro numero entero:");
         numero2 = Entrada.entero();
         // If para combrobar si son iguales
         if (numero1 % numero2 == 0) {
              System.out.println("Son multiplos");
         }

         else {
              System.out.println("No son multiplos");
         }
     }

}

