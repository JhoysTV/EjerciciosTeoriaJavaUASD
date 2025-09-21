class MapaAula
{
	private String[][] butaca = new String[3][4];
	
	
	public String asignaButaca(String p_nombre)
	{
		String lv_butaca[][] = new String[3][4];
		for (int fila = 0 ; fila < 3 ; fila++ ) 
		{
			for (int col = 0 ; col < 4 ; col++ ) 
			{
				if (butaca[ fila ][ col ] == null)
				{
					butaca[fila][col] = p_nombre; 
				System.out.println("Posicion de la butaca: [" +fila+"]" + "["+col+"]" );
					break;
				}
			}
			break;
		}
		return p_nombre;
	}
	
	public void mostrarMapaAula()
	{
		for(int fila = 0; fila < 3; fila++)
		{
			for(int col = 0; col < 4; col++)
			{
				if(butaca[fila][col] == null)
				{
					System.out.println("Butaca vacia");
					break;
				}
				System.out.println("El estudiante: " + butaca[fila][col] + " ocupa la posicion ["+fila+"]"+"["+col+"]");
			}
		}
	}
	
	public String buscarButaca(String p_nombre)
	{
		for (int fila = 0 ; fila < 3 ; fila++) 
		{
			for (int col = 0 ; col < 4 ; col++) 
			{
				if ( (butaca[fila][col] != null) && (butaca[fila][col].equals(p_nombre) == true) )
				{
					System.out.println("El estudiante: " + p_nombre + " ocupa la posicion ["+fila+"]"+"["+col+"]");
				}
				else 
				{
					System.out.println("El estudiante " + p_nombre + " no se ha encontrado.");
					break;
				}
				break;
				
			}
			
			break;
		}
		
		return p_nombre;
	}
	
}