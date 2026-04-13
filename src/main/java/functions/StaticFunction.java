package functions;

public class StaticFunction {
	public static void LearnStatic() {
		System.out.println("Learning JAVA");
		String a = "10";
		String b = "20";
		System.out.println(a + b); // Incase of Sting "+" will concordinate the function, it will not add.

		int c = Integer.parseInt(a); // This is a eg of Static Method, which is called by a class and function name
										// without declaring
		int d = Integer.parseInt(b);
		System.out.println(c + d);
	}

	public static void main(String[] args) {
		/*
		 * StaticFunction k = new StaticFunction(); k.LearnStatic(); // If Function
		 * Declared as Static no need to create an object, directly function can be
		 * called
		 */

		StaticFunction.LearnStatic(); // Function can be called with class name
		LearnStatic(); // Function can be called without class name also, if its in a same class

	}

}