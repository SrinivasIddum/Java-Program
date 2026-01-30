package assignmentsFrom_31_to_40;

//Assignment 38: WAP to check if average of all the values present in the array

public class AverageOfArray 
{

	public static void main(String[] args) 
	{
		int [] array1 = new int [4];
		array1 [0]=10;
		array1 [1]=20;
		array1 [2]=50;
		array1 [3]=40;
		
		int sum=0;
		double avg=0;
		
		for (int i=0; i<array1.length; i++)
		{
			sum=sum+array1[i];
		}
		avg=sum/array1.length;
		System.out.println("Average of the Array is: "+avg);

	}

}
