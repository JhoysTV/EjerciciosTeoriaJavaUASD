/*Estudiante: Jhoys A. Alcantara V
Matricula: 100276330
Asignatura INF-514 Programacion II
*/

public class Cliente {

  public int clienteID = 0; // Valor de ID incial para el cliente
  public String nombre = "Jhoys Argenis Alcantara Vargas"; // inicializado
  public String email = "Jhoys05@gmail.com"; // inicializado

  // Este metodo muestra los valores para un articulo
  public void muestraClienteInfo() {
    System.out.println("|----------------------------------|");
    System.out.println("|*****Informacionn del Cliente*****|");
    System.out.println("|----------------------------------|");
    System.out.println(" ID Cliente: " + clienteID);
    System.out.println(" Nombre:" + nombre);
    System.out.println(" Email: " + email);
    System.out.println("|----------------------------------|");
  } // fin metodo muestra
} // fin de la clase