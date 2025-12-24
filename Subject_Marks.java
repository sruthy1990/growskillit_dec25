package myprojects;

import java.util.Scanner;

public class Subject_Marks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        // Declare variables to store marks and results
        int marks1, marks2, marks3;
        boolean result;

        // Prompt the user to enter marks for each subject
        System.out.println("Enter the marks for three subjects (out of 100):");
        System.out.print("Subject 1 marks: ");
        marks1 = scanner.nextInt(); // Read input for subject 1

        System.out.print("Subject 2 marks: ");
        marks2 = scanner.nextInt(); // Read input for subject 2

        System.out.print("Subject 3 marks: ");
        marks3 = scanner.nextInt(); // Read input for subject 3

        System.out.println("Passed?...true/false?");
        result= scanner.nextBoolean();
        
        System.out.println("\n--- Subject Marks and Results ---");
        System.out.println("Subject 1 Marks: " + marks1);
        System.out.println("Subject 2 Marks: " + marks2);
        System.out.println("Subject 3 Marks: " + marks3);
        System.out.print("Result:");
        if(result==true)
        {
        	System.out.println("Passed");
        }
        else
        {
        	 System.out.println("Failed");	
        }
       
        
        
	}

}
