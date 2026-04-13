package functions;

public class Variables {
	// Instance Variable or Global Variable
	int c; // Default value to integer is "0"

	void addNumbers(int a, int b) {
		System.out.println("Printing Default value of a Integer, When it's not Declared");
		System.out.println(c); // If variable is not declared as local, it will fetch from global or Instance
								// Variable

		System.out.println("SUM of Numbers without any value for Global Variable");
		System.out.println(a + b + c);

		int c = 20;
		System.out.println("SUM of Numbers after declaring as a Local Variable");
		System.out.println(a + b + c); // If Declared it will take local variable

		System.out.println("SUM of Numbers if \"this\" KeyWord is Used");
		System.out.println(a + b + this.c); // If "this" keyword is used it will take global variable
	}

	public static void main(String[] args) {
		Variables addition = new Variables();
		addition.addNumbers(25, 16);
	}
}