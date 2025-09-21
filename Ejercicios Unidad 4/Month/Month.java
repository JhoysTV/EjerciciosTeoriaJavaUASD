/*Jhoys A. Alcantara Vargas.
 Matricula: 100276330*/
 
public class Month
{
	private int monthNumber;
    public Month ()
    {
       monthNumber=12;
    }

  public void set_month(int mes)
    {
	   monthNumber=mes;
    }
    public void displayMonth()
    {


    	String monthString;

        switch (monthNumber) 
		{

            case 1:  monthString = "Enero";
                     break;

            case 2:  monthString = "Febrero";
                     break;

            case 3:  monthString = "Marzo";
                     break;

            case 4:  monthString = "Abril";
                     break;

            case 5:  monthString = "Mayo";
                     break;

            case 6:  monthString = "Junio";
                     break;

            case 7:  monthString = "Julio";
                     break;

            case 8:  monthString = "Agosto";
                     break;

            case 9:  monthString = "Septiembre";
                     break;

            case 10: monthString = "Octubre";
                     break;

            case 11: monthString = "Noviembre";
                     break;

            case 12: monthString = "Diciembre";
                     break;

            default: monthString = "Registro Invalido";
                     break;
        }

           System.out.println(monthString);
    }

}
