package assignmentsFrom_31_to_40;

//Assignment 34: WAP to enter the value of Array at run time

import java.util.Arrays;
import java.util.Scanner;

//Assignment 34: WAP to enter the value of Array at run time

public class ArrayAtRunTime 
{

	public static void main(String[] args) {
		Scanner s1=new Scanner (System.in);
		System.out.println("Enter the size of an Array");
		int [] number = new int [s1.nextInt()];
		
		for (int i=0; i<number.length; i++)
		{
			System.out.println("Please enter the value at index "+i);
			number [i]= s1.nextInt();
		}
		System.out.println(Arrays.toString(number));
		s1.close();
	}

}
