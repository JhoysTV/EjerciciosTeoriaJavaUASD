/* 
Jhoys A. Alcantara V.
Matricula: 100276330.
*/
public class Sequence2 {

    private int firstNumber = 0; 
    private int secondNumber = 1; 
    private int nextNumber;
    static final  int SEQUENCE_COUN=10;

public void displaySequence(){
	System.out.println(firstNumber);
        System.out.println(secondNumber);

    nextNumber = firstNumber + secondNumber ;

for(int i = 0; i<8; i++) {
    System.out.println(nextNumber);
    firstNumber = secondNumber;
    secondNumber = nextNumber;
    nextNumber = firstNumber + secondNumber ;
}

}

}
