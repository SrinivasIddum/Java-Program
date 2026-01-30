package assignmentsFrom_31_to_40;

//Assignment 32: WAP onreverse the string 
public class StringReverse 
{

	public static void main(String[] args) 
	{
		String input="Srinivas";
		String output="";
		
		for(int i=input.length()-1; i>=0; i--) 
		{
			
			char c1=input.charAt(i);
			output = output+c1;
		}
		System.out.println("Input is: "+input);
		System.out.println("Output is: "+output);
		

	}

}
