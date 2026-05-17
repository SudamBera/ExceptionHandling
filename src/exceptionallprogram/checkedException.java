package exceptionallprogram;

import java.io.*;

public class checkedException {

	public static void main(String[] args) throws FileNotFoundException {

		try {
			
			System.out.println("sudam");

			FileInputStream fis = new FileInputStream(
					"\"C:\\Users\\sudam.bera\\Desktop\\CBI- TSI CLL Work out for 20th Dec 2023.xlsx\"");
			System.out.println("HI");
		
		} catch (FileNotFoundException e) {
			System.out.println("Hello");

		}

	}

}
