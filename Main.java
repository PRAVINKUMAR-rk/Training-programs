import java.util.*;
class Main
{
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the number to find : ");
		long n=sc.nextLong();
		if(n%5==0)
		{
			System.out.println("It is divisible by 5");
		}
		else
		{
			System.out.println("It is not divisible by 5");
		}
	}
}