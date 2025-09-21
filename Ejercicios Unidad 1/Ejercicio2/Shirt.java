public class Shirt {

public int shirtID = 100276330; // Default ID for the shirt 
public String description = "-description required-"; // default
// the color codes are R=Red, B=Blued, G=Green, U=Unset
public char colorCode= 'U';
public double price = 10.0; // Default quantity for all shirts 
public int quantityInStock=0; // Default quantity for all shirts

//This method displays the values for an item
public void displayShirtInformation() {
	System.out.println("Shirt ID: " + shirtID);
	System.out.println("shirt description: " + description);
	System.out.println("Color Code: " + colorCode);
	System.out.println("Shirt pride: " + price);
	System.out.println("Quantity in stock: " + quantityInStock);
} // end of display method 
} // end of class 


