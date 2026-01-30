package assignmentsFrom_31_to_40;

//Assignment 35: WAP to copy the value of one array into another

import java.util.Arrays;

public class OneArrayToAnotherArray 
{

	public static void main(String[] args)
	{
		int [] array1 = new int [3];
		array1 [0]=10;
		array1 [1]=20;
		array1 [2]=30;
		
		int [] array2 = new int [array1.length];
		array2 [0]= array1 [0];
		array2 [1]= array1 [1];
		array2 [2]= array1 [2];
		
		System.out.print("Array1 values are: ");
		System.out.println(Arrays.toString(array1));
		System.out.print("Array2 values are: ");
		System.out.println(Arrays.toString(array2));

	}

}
