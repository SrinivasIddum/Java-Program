package assignmentsFrom_31_to_40;

//Assignment 36: WAP to copy the value of one array into another in reverse order

import java.util.Arrays;

public class ArrayInReverseOrder 
{

	public static void main(String[] args) 
	{
		int [] array1 = new int [4];
		array1 [0]=10;
		array1 [1]=20;
		array1 [2]=30;
		array1 [3]=40;
		
		int array2[]=new int [array1.length];
		for (int i=0, j=3; i<array1.length; i++, j--)
		{
			array2[j] = array1[i];
		}
		System.out.print("Input Array values are: ");
		System.out.println(Arrays.toString(array1));
		System.out.print("Output Array values are: ");
		System.out.println(Arrays.toString(array2));

	}

}
