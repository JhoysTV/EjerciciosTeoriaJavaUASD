/*Estudiante: Jhoys A. Alcantara V
Matricula: 100276330
Asignatura INF-514 Programacion II
*/

public class PruebaCliente {
   
  public static void main (String args[]) {
 
    Cliente miCliente = new Cliente();
	Cliente tuCliente = new Cliente();
  
    miCliente.muestraClienteInfo();
	tuCliente.muestraClienteInfo();

	
	tuCliente.clienteID=111;
	tuCliente.nombre="Santo Alcantara Perez";
	tuCliente.email="santoalcantara@gmail.com";
	
	System.out.println("|----------------------------------|");
        System.out.println("| *******Segunda Impresion*******  |");
        System.out.println("|----------------------------------|");
	miCliente.muestraClienteInfo();
	tuCliente.muestraClienteInfo();
  } 
}
