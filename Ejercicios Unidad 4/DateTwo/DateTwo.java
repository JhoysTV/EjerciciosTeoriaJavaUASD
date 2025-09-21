/*Imprimer los dias de la semana con un  If/else
 Jhoys A. Alcantara Vargas.
 Matricula: 100276330
*/

public class DateTwo{
	
private int dayNumber;

public DateTwo(){
	dayNumber=6;
}
public void setDate (int day)
{
	dayNumber=day;
}
public void displayDay()
{
	String stringmes;
        
    if (dayNumber == 1)
{
	stringmes = "Lunes";
}
    else if (dayNumber == 2)
{
	stringmes = "Martes";
}
    else if (dayNumber == 3)
{
	stringmes = "Miercoles";
}
    else if (dayNumber == 4)
{
	stringmes = "Jueves";
}
    else if (dayNumber == 5)
{
	stringmes = "Viernes";
}
    else if (dayNumber == 6)
{
	stringmes = "Sabado";
}
    else if (dayNumber == 7)
{
	stringmes = "Domingo";
}
    else {
	stringmes = "Opcion Incorrecta";
}
    System.out.println(stringmes);
}
}
