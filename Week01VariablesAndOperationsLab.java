//
// Copyright (c) 2023 Promineo Tech
// Author:  Promineo Tech Academic Team
// Subject:  Variables & Operations Lab
// Java Week 01 Lab  
//
package Week1;

public class Week01VariablesAndOperationsLab {

	public static void main() {
		
		System.out.println("Week 1 Lab".toUpperCase());  //test displaying as upper case
		System.out.println(); // This prints an empty line

		// 1. Create a variable to hold the quantity of 
		//		available plane seats left on a flight		
		int availablePlaneSeats = 5;
		
		// 2. Create a variable to hold the cost of groceries at checkout
		double costOfGroceries = 15.85;
		String formattedCostOfGroceries = String.format("%.2f", costOfGroceries); // %.2f to always show two decimal places
		
		// 3. Create a variable to hold a person's middle initial
		char middleInitial = 'G';
	
		// 4. Create a variable to hold true if it's hot outside 
		//		and false if it's cold outside
		boolean isHotOutside = true;
		
		// 5. Create a variable to hold a customer's first name
		String customerFirstName = "George";
		
		// 6. Create a variable to hold a street address
		String streetAddress = "555 Main Avenue";

		// 7. Print all variables to the console
		System.out.println("Available Seats on Flight: " + availablePlaneSeats);
		System.out.println("Cost of Groceries at Checkout: $" + costOfGroceries);
		System.out.println("Cost of Groceries at Checkout: $" + formattedCostOfGroceries);
		System.out.println("Middle Initial: " + middleInitial);
		System.out.println("It is hot outside: " + isHotOutside);
		System.out.println("Customer First Name: " + customerFirstName);
		System.out.println("Street Address: " + streetAddress);

		// 8. A customer booked 2 plane seats, 
		//		remove 2 seats from the available seats variable
		//availablePlaneSeats = availablePlaneSeats - 2;
		availablePlaneSeats -= 2;
		System.out.println("Available Seats on Flight: " + availablePlaneSeats);
		
		// 9. Impulse candy bar purchase, add 2.15 to the grocery total
		// 		costOfGroceries = costOfGroceries + 2.15;
		//costOfGroceries = costOfGroceries + 2.15;
		costOfGroceries += 2.15;
		System.out.println("Cost of Groceries at Checkout: $" + costOfGroceries);
		formattedCostOfGroceries = String.format("%.2f", costOfGroceries); // %.2f to always show two decimal places
		System.out.println("Cost of Groceries at Checkout: $" + formattedCostOfGroceries);

		// 10.  The birth certificate was printed incorrectly, 
		//		change the middle initial to something else
		middleInitial = 'R';
		System.out.println("Middle Initial: " + middleInitial);

		// 11.  The season has changed, update the hot outside 
		//			variable to be opposite of what it was
		//isHotOutside = false;
		isHotOutside = !isHotOutside;
		System.out.println("It is hot outside: " + isHotOutside);

		// 12.  Create a new variable called full name using the customer's first name, 
		//			the middle initial, and a last name of your choice
		String fullCustomerName = customerFirstName + " " + middleInitial + ". " + "Albertson";
		System.out.println("Full Customer Name: " + fullCustomerName);

		// 13.  Print a line to the console that introduces the customer and says they live
		// 			at the address variable
		System.out.println("Hi my name is " + fullCustomerName + " and I live at " + streetAddress + ".");
		
	}
}