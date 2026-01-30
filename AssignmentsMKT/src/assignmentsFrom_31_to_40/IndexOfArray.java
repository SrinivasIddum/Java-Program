package assignmentsFrom_31_to_40;

//Assignment 40: WAP to check if 100 is a part of the Array and diaplay its indexing

public class IndexOfArray 
{

	public static void main(String[] args) 
	{
		int [] array = new int[5];
		array [0] = 121;
		array [1] = 221;
		array [2] = 331;
		array [3] = 441;
		array [4] = 100;
		
		int numberToCheck=100;
		boolean found = false;
		
		for(int i=0; i<array.length; i++)
		{
			if (numberToCheck == array[i])
			{
				found = true;
				System.out.println("The index of 100 is: "+ i);
				break;
			}
		}
		if (found)
		{
			System.out.println(numberToCheck +" is parat of Array");
		}
		else
		{
			System.out.println(numberToCheck +" is not parat of Array");
		}
	}

}
