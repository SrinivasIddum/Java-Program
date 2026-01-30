package assignmentsFrom_31_to_40;

//Assignment 33: WAP on palindrome

public class StringPalindrome 
{

	public static void main(String[] args) 
	{
		String input="deetfd";
		String output="";
		
		for(int i=input.length()-1; i>=0; i--)
		{
			char c1= input.charAt(i);
			output=output+c1;
		}
		System.out.println("Input is: "+input);
		System.out.println("Output is: "+output);
		
		if (input.equals(output))
		{
			System.out.println("Palendome");
		}
		else
		{
			System.out.println("Not Palendrom");
		}

	}

}
