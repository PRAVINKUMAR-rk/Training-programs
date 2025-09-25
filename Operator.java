import java.util.*;
class Operator
{
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any two values");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int result=(a*b)+a-b+(a/b)+(a++)+(a+b)+(b--)+(--a)+(--b);	
		System.out.println("The computed value will be : " +result);
	}
}