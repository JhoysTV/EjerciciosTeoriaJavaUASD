public class EscalaVacacional{
	

	private int [] diasVacaciones;


	public void setEscalaVacacional(){

		diasVacaciones = new int [7];

		diasVacaciones[0]=10;
		diasVacaciones[1]=15;
		diasVacaciones[2]=15;
		diasVacaciones[3]=15;
		diasVacaciones[4]=20;
		diasVacaciones[5]=20;
		diasVacaciones[6]=25;
	}


	public void muestraDiasVacaciones(int aniosDeServicio){

 
     System.out.println("Sus Vacaciones son " + diasVacaciones[aniosDeServicio] + " Dias");


	}
}