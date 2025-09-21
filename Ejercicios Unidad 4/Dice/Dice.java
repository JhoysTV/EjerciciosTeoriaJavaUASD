/*
Jhoys A. Alcantara Vargas.
Matricula: 100276330
*/

public class Dice{	
    private int diceNumber1;
    private int diceNumber2;
    private int control=1;

public void throwDice(){

    do{
        diceNumber1 = (int)( Math.random()*6 + 1 );
        diceNumber2 = (int)( Math.random()*6 + 1 );
        control ++;

    System.out.println("\n----------------------(" + (control -1) + ")");
    System.out.println("\nDado A: " + diceNumber1);
    System.out.println("Dado B: " + diceNumber2);
}
    while (control < 11);

}

}
