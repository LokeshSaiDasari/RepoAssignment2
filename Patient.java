/*
 * Class: CMSC203 
 * Instructor: Ahmed Tarek
 * Description: The Patient Class stores data passed into its accessors as variables, and displays them
 * using mutator methods used in a toString method.
 * Due: 10/01/2025
 * Platform/compiler: Javac
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Lokesh Sai Dasari
*/

/**The Patient class prompts the user to enter information about a patient, and displays the 
 * information after it has all been entered.
 * @author Lokesh Sai Dasari
 * @version 1.0.0
 * 
 */

public class Patient {
	private String firstName, middleName, lastName, streetAddress, city, state, phoneNumber,
	emergencyName, emergencyNumber;
	private int zip;
	
	public static void main(String[] args) {
		System.exit(0);
	}
	/**no-args constructor
	 */
	Patient (){
	}
	/**The constructor initializes the name attributes of a patient to private fields
	 * 
	 * @param firstName first name of patient
	 * @param middleName middle name of patient
	 * @param lastName last name of patient
	 */
	public Patient (String firstName, String middleName, String lastName){
		this.firstName = firstName;
		this.middleName = middleName;
		this.lastName = lastName;
	}
	/**The constructor initializes the patients other attributes to private fields
	 * 
	 * @param streetAddress street address 
	 * @param city city address
	 * @param state state address 
	 * @param zip ZIP code
	 * @param phoneNumber phone number of patient
	 * @param emergencyName name of emergency contact
	 * @param emergencyNumber phone number of emergency contact 
	 */
	public Patient (String streetAddress, String city, String state, int zip, String phoneNumber,
		String emergencyName, String emergencyNumber) {
		this.streetAddress = streetAddress;
		this.city = city;
		this.state = state; 
		this.zip = zip;
		this.phoneNumber = phoneNumber;
		this.emergencyName = emergencyName;
		this.emergencyNumber = emergencyNumber;
	}
	
	
	/**Assigns the argument value to a private field of the class.
	 * @param val first name of patient
	 */
	public void setFirstName(String val) {
		firstName = val;
	}
	/**Assigns the argument value to a private field of the class.
	 * @param val middle name of patient
	 */
	public void setMiddleName(String val) {
		middleName = val;
	}
	/**Assigns the argument value to a private field of the class.
	 * @param val last name of patient
	 */
	public void setLastName(String val) {
		lastName = val;
	}
	/**Assigns the argument value to a private field of the class.
	 * @param val street address
	 */
	public void setStreetAddress(String val) {
		streetAddress = val;
	}
	/**Assigns the argument value to a private field of the class.
	 * @param val city address
	 */
	public void setCity(String val) {
		city = val;
	}
	/**Assigns the argument value to a private field of the class.
	 * @param val state address
	 */
	public void setState(String val) {
		state = val;
	}
	/**Assigns the argument value to a private field of the class.
	 * @param val ZIP code
	 */
	public void setZip(int val) {
		zip = val;
	}
	/**Assigns the argument value to a private field of the class.
	 * @param val phone number of patient
	 */
	public void setPhoneNumber(String val) {
		phoneNumber = val;
	}
	/**Assigns the argument value to a private field of the class.
	 * @param val name of emergency contact 
	 */
	public void setEmergencyName(String val) {
		emergencyName = val;
	}
	/**Assigns the argument value to a private field of the class.
	 * @param val phone number of emergency contact 
	 */
	public void setEmergencyNumber(String val) {
		emergencyNumber = val;
	}
	
	
	/**getFirsName method
	 * @return first name of patient
	 */
	public String getFirstName() {
		return firstName;
	}
	/**getMiddleName method
	 * @return middle name of patient
	 */
	public String getMiddleName() {
		return middleName;
	}
	/**getLastName method
	 * @return last name of patient
	 */
	public String getLastName() {
		return lastName;
	}
	/**getStreetAddress method
	 * @return street address
	 */
	public String getStreetAddress() {
		return streetAddress;
	}
	/**getCity method
	 * @return city address
	 */
	public String getCity() {
		return city;
	}
	/**getState method
	 * @return state address
	 */
	public String getState() {
		return state;
	}
	/**getZip method
	 * @return ZIP code
	 */
	public int getZip() {
		return zip;
	}
	/**getPhoneNumber method
	 * @return phone number of patient
	 */
	public String getPhoneNumber() {
		return phoneNumber;
	}
	/**getEmergencyName method
	 * @return name of emergency contact
	 */
	public String getEmergencyName() {
		return emergencyName;
	}
	/**getEmergencyNumber method
	 * @return phone number of emergency contact
	 */
	public String getEmergencyNumber() {
		return emergencyNumber;
	}
	
	
	/**buildFullName method
	 * @return concatenation of the return values of getFirstName, getMiddleName, and getLastName methods.
	 */
	public String buildFullName() {
		return (getFirstName() + " " + getMiddleName() + " " + getLastName());
	}
	/**buildAddress method	
	 * @return concatenation of the return values of getStreetAddress, getCity, getState, getZip methods.
	 */
	public String buildAddress() {
		return (getStreetAddress() + " " + getCity() + " " + getState() + " " + getZip());
	}
	/**buildEmergencyContact method
	 * @return concatenation of the return values of getEmergencyName method and getEmergencyNumber method.
	 */
	public String buildEmergencyContact() {
		return (getEmergencyName() + " " + getEmergencyNumber());
	}
	@Override
	/**toString method
	 * @return concatenation of return values of buildFullName, buildAddress, buildEmergencyContact methods.
	 */
	public String toString() {
		return ("  Name: " + buildFullName() + "\n" + "  Address: " + buildAddress() + "\n" +
				"  EmergencyContact: " + buildEmergencyContact());
	}
}
