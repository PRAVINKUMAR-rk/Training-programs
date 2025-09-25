import java.util.*;
class CF
{
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Which one do you prefer ? \n To find Celsius enter -> 1 \n To find Fahrenheit enter -> 2");
		int n=sc.nextInt();
		switch(n)
		{
			case 1:
			{
				System.out.println("Enter the Fahrenheit value : ");
				double f=sc.nextDouble();
				double c=(f-32)*5/9;
				System.out.println("The equivalent Celsius value for this Fahrenheit will be : "+c);
				break;
			}
			case 2:
			{
				System.out.println("Enter the Celsius value : ");
				double c=sc.nextDouble();
				double f=(c*9/5)+32;
				System.out.println("The equivalent Fahreheit value for this Celsius will be : "+f);
				break;
			}
			default:
			{
				System.out.println("Invalid Choice !! Program Terminated.....");
			}
		}
	}
}