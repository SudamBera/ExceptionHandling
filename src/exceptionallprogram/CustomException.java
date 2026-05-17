package exceptionallprogram;

import java.util.Scanner;

public class CustomException {
	private int pinnumber = 1234;
	private float balance = 500000;

	public void withdraw() {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter amount to withdraw");
		int amount = sc.nextInt();
		System.out.println("Enter the pinnumber");
		int pinNumber = sc.nextInt();

		int attempt = 1;

		if (this.pinnumber == pinNumber) {

			System.out.println("collect the cash");

			balance = balance - amount;

			System.out.println("remaining balance is:" + balance);

		} else {

			while (this.pinnumber != pinNumber) {

				if (attempt == 3) {

					throw new cardBlockException();
				} else {
					attempt++;
				}
				System.out.println("invalid pin number please inter pinnumber");
				pinNumber = sc.nextInt();

			}
		}
	}

	public static void main(String[] args) {
		CustomException e = new CustomException();

		e.withdraw();
	}
}
