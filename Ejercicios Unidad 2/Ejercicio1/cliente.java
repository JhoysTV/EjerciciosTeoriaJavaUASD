public class cliente {

public int ID = 100276330;
public char EstadoCliente = 'N';
public double ValorComprado = 10000;
    
  public void mostrarClienteInfo() {

        System.out.println (" Informacion del Cliente: ");
		System.out.println ("-------------------------");
		System.out.println (" ID del CLiente: " + ID);
		System.out.println ("Estado del CLiente (N=Nuevo, V=Viejo): " + EstadoCliente);
		System.out.println ("Valor Comprado por cCliente: " + ValorComprado);
  }
}