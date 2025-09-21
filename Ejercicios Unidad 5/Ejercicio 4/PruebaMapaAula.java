public class PruebaMapaAula{

  public static void main(String args[]){
    
    MapaAula cm =new MapaAula();

	System.out.println("\n*** ASIGNACION DE BUTACAS ***");
    
    cm.asignaButaca("Romery");

   
    cm.asignaButaca("Bianni");

   
    cm.asignaButaca("Carlos");

  
    cm.asignaButaca("Julian"); 
    
	System.out.println("\n*** MOSTRANDO BUTACAS ***");
    
    cm.mostrarMapaAula();
	
    System.out.println("\n*** BUSCANDO BUTACAS ***");
    
    cm.buscarButaca("Jhoys");

   
    cm.buscarButaca("Danny");


  } 
 }
