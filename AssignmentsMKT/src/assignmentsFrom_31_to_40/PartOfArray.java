package assignmentsFrom_31_to_40;

//Assignment 39: WAP to check if 100 is a part of the Array
public class PartOfArray 
{

	public static void main(String[] args) 
	{
		int [] array1 = new int [4];
		array1 [0]=10;
		array1 [1]=20;
		array1 [2]=50;
		array1 [3]=40;
		
		int numberToCheck = 101;
		boolean found = false;
		
		for (int i=0; i<array1.length; i++)
		{
			if (numberToCheck == array1[i])
			{
				found = true;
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
