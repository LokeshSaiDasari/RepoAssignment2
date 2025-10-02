/*
 * Class: CMSC203 
 * Instructor: Ahmed Tarek
 * Description: The PatientDriverApp class prompts the user to enter information about a patient and their,
 * and their procedures, and displays the information after it has all been entered.
 * Due: 10/01/2025
 * Platform/compiler: Javac
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Lokesh Sai Dasari
*/

/**The PatientDriverApp class prompts the user to enter information about a patient and their,
 * and their procedures, and displays the information after it has all been entered.
 * @author Lokesh Sai Dasari
 * @version 1.0.0
 * 
 */

import java.util.Scanner;
import java.util.InputMismatchException;

public class PatientDriverApp {

	public static void main(String[] args) {
		boolean retry = true;
		
		try (Scanner scan = new Scanner(System.in)) {
		// Instances of classes are created
		Patient patient = new Patient();
		Procedure procedure1 = new Procedure();
		Procedure procedure2 = new Procedure();
		Procedure procedure3 = new Procedure();
		
		//Prompts the user to enter information about the patient, which is then stored.
		System.out.println("Enter the following patient information:");
		System.out.print("Patient First Name: ");
		patient.setFirstName(scan.nextLine());
		System.out.print("Patient Middle Name: ");
		patient.setMiddleName(scan.nextLine());
		System.out.print("Patient Last Name: ");
		patient.setLastName(scan.nextLine());
		System.out.print("Street Address: ");
		patient.setStreetAddress(scan.nextLine());
		System.out.print("City: ");
		patient.setCity(scan.nextLine());
		System.out.print("State: ");
		patient.setState(scan.nextLine());
		while(retry == true) {
			System.out.print("Zip code: ");
			try {
				patient.setZip(scan.nextInt());
				retry = false;
				scan.nextLine();
			} // If the input value is not an integer, an error is produced
			catch(InputMismatchException error) {
				System.out.println("Error: invalid input. Please enter a numeric value:");
				scan.nextLine();
			}
		}
		retry=true;
		System.out.print("Phone Number: ");
		patient.setPhoneNumber(scan.nextLine());
		System.out.print("Emergency Contact's Name: ");
		patient.setEmergencyName(scan.nextLine());
		System.out.print("Emergency Contact's Number: ");
		patient.setEmergencyNumber(scan.nextLine());
		
		//Prompts user to enter information for Procedure 1
		System.out.println("\nFor Procedure #1");
		System.out.print("Procedure Name: ");
		procedure1.setProcedureName(scan.nextLine());
		System.out.print("Procedure Date: ");
		procedure1.setProcedureDate(scan.nextLine());	
		System.out.print("Practitioner Name: ");
		procedure1.setPractitionerName(scan.nextLine());
		while(retry == true) {
			System.out.print("Charges: ");
			try {
				procedure1.setProcedureCharges(scan.nextDouble());
				retry = false;
				// If the input value is less than 0, an error is produced
				while (procedure1.getProcedureCharges() < 0) {
					System.out.println("Error: invalid input. Do not enter a negative number:\nCharges: ");
					procedure1.setProcedureCharges(scan.nextDouble());
				}
				scan.nextLine();
			} // If the input value is not a double, an error is produced
			catch(InputMismatchException error) {
				System.out.println("Error: invalid input. Please enter a numeric value:");
				scan.nextLine();
			}
		}
		retry=true;
		
		//Prompts user to enter information for Procedure 2
		System.out.println("\nFor Procedure #2");
		System.out.print("Procedure Name: ");
		procedure2.setProcedureName(scan.nextLine());
		System.out.print("Procedure Date: ");
		procedure2.setProcedureDate(scan.nextLine());	
		System.out.print("Practitioner Name: ");
		procedure2.setPractitionerName(scan.nextLine());
		while(retry == true) {
			System.out.print("Charges: ");
			try {
				procedure2.setProcedureCharges(scan.nextDouble());
				retry = false;
				// If the input value is less than 0, an error is produced
				while (procedure2.getProcedureCharges() < 0) {
					System.out.println("Error: invalid input. Do not enter a negative number:\nCharges: ");
					procedure2.setProcedureCharges(scan.nextDouble());
				}
				scan.nextLine();
			} // If the input value is not a double, an error is produced
			catch(InputMismatchException error) {
				System.out.println("Error: invalid input. Please enter a numeric value:");
				scan.nextLine();
			}
		}
		retry=true;
		
		//Prompts user to enter information for Procedure 3
		System.out.println("\nFor Procedure #3");
		System.out.print("Procedure Name: ");
		procedure3.setProcedureName(scan.nextLine());
		System.out.print("Procedure Date: ");
		procedure3.setProcedureDate(scan.nextLine());	
		System.out.print("Practitioner Name: ");
		procedure3.setPractitionerName(scan.nextLine());
		while(retry == true) {
			System.out.print("Charges: ");
			try {
				procedure3.setProcedureCharges(scan.nextDouble());
				retry = false;
				// If the input value is less than 0, an error is produced
				while (procedure3.getProcedureCharges() < 0) {
					System.out.println("Error: invalid input. Do not enter a negative number:\nCharges: ");
					procedure3.setProcedureCharges(scan.nextDouble());
				}
				scan.nextLine();
			} // If the input value is not a double, an error is produced
			catch(InputMismatchException error) {
				System.out.println("Error: invalid input. Please enter a numeric value:");
				scan.nextLine();
			}
		}
		retry=true;
		
		System.out.println("\nPatient Info: ");
		displayPatient(patient);
		System.out.println("\n");
		
		displayProcedure(procedure1);
		System.out.println("\n");
		displayProcedure(procedure2);
		System.out.println("\n");
		displayProcedure(procedure3);
		System.out.println("\n");
		
		System.out.printf("\nTotal Charges: $%.2f", calculateTotalCharges(procedure1, procedure2, procedure3));
		System.out.println("\nThe program was developed by a student: Lokesh Sai Dasari 09/29/2025");
		System.out.println("M-number: M21214088");
		}
	}
	
	/**Displays the information entered by the user using attributes stored in an instance
	 * of the Patient class.
	 * @param patient
	 */
	public static void displayPatient(Patient patient) {
		System.out.println(patient.toString());
	}
	/**Displays the information entered by the user using attributes stored in an instance
	 * of the Procedure class.
	 * @param procedure
	 */
	public static void displayProcedure(Procedure procedure) {
		System.out.println(procedure.toString());
	}
	/**Calculates the total charges by obtaining attributes stored in three instances
	 * of the Procedure class, and then adding them.
	 * @param proc1 The first object of the Procedure class
	 * @param proc2 The second object of the Procedure class
	 * @param proc3 The third object of the Procedure class
	 * @return The sum of proc1, proc2, and proc3
	 */
	public static double calculateTotalCharges(Procedure proc1, Procedure proc2, Procedure proc3) {
		return ((double)proc1.getProcedureCharges() + (double)proc2.getProcedureCharges() 
		+ (double)proc3.getProcedureCharges());
	}
}
