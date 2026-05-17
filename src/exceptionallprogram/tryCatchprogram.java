package exceptionallprogram;

public class tryCatchprogram {

	public static void main(String[] args) {

		int[] x = { 1, 3, 5, 7 };

		try {
			System.out.println(x[4]);

		} catch (ArrayIndexOutOfBoundsException e) {

			System.out.println("ArrayIndexOutOfBoundsException");

		}

		System.out.println("continue");
	}

}
