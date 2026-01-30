package assignmentsFrom_31_to_40;

import java.util.Arrays;

//Assignment 37: WAP to check if two arrays are equal

public class CheckTowArraysEqual 
{

	public static void main(String[] args) 
	{
		int [] array1 = new int [4];
		array1 [0]=10;
		array1 [1]=20;
		array1 [2]=50;
		array1 [3]=40;
		
		int array2[]=new int [array1.length];
		array2 [0]=10;
		array2 [1]=20;
		array2 [2]=30;
		array2 [3]=40;
		
		boolean b1 = Arrays.equals(array1, array2);
		if (b1==true)
		{
			System.out.println("Arrays are equal");
		}
		else
		{
			System.out.println("Arrays are Not equal");
		}

	}

}
