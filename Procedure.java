/*
 * Class: CMSC203 
 * Instructor: Ahmed Tarek
 * Description: The Procedure class stores data passed into its accessors as variables, and displays them
 * using mutator methods used in a toString method.
 * Due: 10/01/2025
 * Platform/compiler: Javac
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Lokesh Sai Dasari
*/

/**The Procedure class defines accessor and mutator methods for an instance of the class, and a 
 * void method to display the attributes of a Procedure object.
 * @author Lokesh Sai Dasari
 * @version 1.0.0
 * 
 */

public class Procedure {
	private String procedureName, procedureDate, practitionerName;
	private double procedureCharges;
	
	public static void main(String[] args) {
		System.exit(0);
	}
	
	/**no-args constructor
	 */
	public Procedure() {
	}
	/**The constructor initializes the attributes of procedureName and procedureDate to private fields.
	 * @param procedureName name of the procedure
	 * @param procedureDate date of the procedure
	 */
	public Procedure(String procedureName, String procedureDate) {
		this.procedureName = procedureName;
		this.procedureDate = procedureDate;
	}
	/**The constructor initializes the attributes of practitionerName and procedureCharges to private fields
	 * @param practitionerName name of practitioner 
	 * @param procedureCharges charges of procedure 
	 */
	public Procedure(String practitionerName, double procedureCharges) {
		this.practitionerName = practitionerName;
		this.procedureCharges = procedureCharges;
	}
	
	
	/**Assigns the argument value to a private field.
	 * @param val name of procedure
	 */
	public void setProcedureName(String val) {
		procedureName = val;
	}
	/**Assigns the argument value to a private field.
	 * @param val date of procedure
	 */
	public void setProcedureDate(String val) {
		procedureDate = val;
	}
	/**Assigns the argument value to a private field.
	 * @param val name of practitioner 
	 */
	public void setPractitionerName(String val) {
		practitionerName = val;
	}
	/**Assigns the argument value to a private field.
	 * @param val charges of procedure
	 */
	public void setProcedureCharges(double val) {
		procedureCharges = val;
	}
	
	
	/**getProcedureName method
	 * @return name of procedure
	 */
	public String getProcedureName() {
		return procedureName;
	}
	/**getProcedureDate method
	 * @return date of procedure
	 */
	public String getProcedureDate() {
		return procedureDate;
	}
	/**getPractitionerName method
	 * @return name of practitioner
	 */
	public String getPractitionerName() {
		return practitionerName;
	}
	/**getProcedureCharges method
	 * @return charges of procedure
	 */
	public double getProcedureCharges() {
		return procedureCharges;
	}
	
	@Override
	/**toString method
	 * @return concatenation of the return values of getProcedureName, getProcedureDate, 
	 * getPractitionerName, and getProcedureCharges methods. 
	 */
	public String toString() {
		return ("\tProcedure: " + getProcedureName() + "\n\tProcedure Date: " + getProcedureDate()
		+ "\n\tPractitioner Name: " + getPractitionerName() + "\n\tCharge: " + getProcedureCharges());
	}
}
