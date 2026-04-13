package functions;

import java.util.Arrays;

public class Array {

	public static void main(String[] args) {
		// Type 1 of Declaring Array
		String[] studentName = { "Maari", "Siva", "Jaga", "Mouli" };
		System.out.println(studentName);
		System.out.println(Arrays.toString(studentName));
		System.out.println(studentName.length);
		System.out.println(studentName[2]);
		try {
			System.out.println(studentName[studentName.length]); // If we try to print value of length directly, we will
																	// get exception because array will always be
																	// length-1
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println(e);
		}
		System.out.println(studentName[studentName.length - 1]); // It will always print last value

		// Type 2 of Declaring Array
		int[] number = new int[4];
		number[0] = 87794;
		number[1] = 78643;
		number[3] = 78393;
		System.out.println(Arrays.toString(number));
		System.out.println(number.length);

	}

}
