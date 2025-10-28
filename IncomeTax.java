/*
Author: Aqeel Mohamamd
Project: Income Tax Calculator
Date: 4/28/2025
*/

import java.util.Scanner;

public class IncomeTax {

	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		boolean continuous = true;
		boolean running = true;
		
		int input;
		int input2;
		int taxableIncome;
		double prevLimit = 0.0;
		double finalTax = 0.0;
		
		double taxRates[] = {0.10, 0.12, 0.22, 0.24, 0.32, 0.35, 0.37};
		double taxBrackets[] = {0, 9950, 40525, 86375, 164925, 209425, 523600};
		
		String  yesOrNo;
		String yes = "Yes";
		String no = "No";
		
		while(running) {
			System.out.println("Welcome to the Income Tax Calculator! Select what you would like to do: ");
			System.out.println("1. Calculate Income Tax");
			System.out.println("2. Exit Program");
			input = scnr.nextInt();
			scnr.nextLine();
			
			if (input == 1) {
				System.out.println("Input your gross income for the month: ");
				continuous = true;
				
				while (continuous) {
					input = scnr.nextInt();
					
					System.out.println("Input your deductions: ");
					input2 = scnr.nextInt();
					taxableIncome = input - input2;
					
					for	(int i = 0; i < taxBrackets.length; i++) {
						if (taxableIncome > taxBrackets[i]) {
							double taxOwed = taxBrackets[i] - prevLimit;
							finalTax += taxOwed * taxRates[i];
							prevLimit = taxBrackets[i];
						}
						else {
							double taxOwed = taxableIncome - prevLimit;
							finalTax += taxOwed * taxRates[i];
							break;
						}
					}
					
					System.out.println("Next, input your tax credits, if you have any: ");
					input = scnr.nextInt();
					scnr.nextLine();
					
					finalTax = finalTax - input;
					System.out.println("The final taxes you owe come out to: " + finalTax);
					
					System.out.println("Would you like to calculate something else? \"Yes\", or \"No\".");
					yesOrNo = scnr.nextLine();
					
					if (yesOrNo.equalsIgnoreCase(no)) {
						System.out.println("Thank you for your time, have a good day!");
						continuous = true;
					}
					
					else if (yesOrNo.equalsIgnoreCase(yes)) {
						continuous = false;
					}
				}
			}
					else if (input == 2) {
						System.out.println("Thank you for your time, have a good day!");
						running = false;
					}
					else {
						System.out.println("Invalid option, select a number from 1 - 2.");
					}
			}
		}
	}

