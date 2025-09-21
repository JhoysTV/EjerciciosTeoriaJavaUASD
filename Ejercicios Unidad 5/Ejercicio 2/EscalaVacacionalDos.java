public class EscalaVacacionalDos{
	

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


	public void muestraDiasVacaciones(){

 

     for (int i =0; i<7; i++){

     System.out.println("Sus Vacaciones son: " + i + " Anios = "  + diasVacaciones[i] + " Dias");

    }

	}
}