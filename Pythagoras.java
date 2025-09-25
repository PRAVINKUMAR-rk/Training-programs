import java.util.*;
class Pythagoras
{
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Which one do you want to find : \n For Hypotenuse type->1\n For Adjacent type->2\n For Oppsite type->3");
		int n=sc.nextInt();
		double result=0;
		switch(n)
		{
			case 1:
			{
				System.out.print("Enter the opposite side value :");
				double op=sc.nextDouble();
				System.out.print("Enter the adjacent side value :");
				double ad=sc.nextDouble();
				double val=(op*op)+(ad*ad);
				result=Math.sqrt(val);
				System.out.println("The hypotenuse side value will be : "+result);
				break;
			}
			case 2:
			{
				System.out.print("Enter the opposite side value :");
				double op=sc.nextDouble();
				System.out.print("Enter the hypotenuse side value :");
				double hy=sc.nextDouble();
				double val=(hy*hy)-(op*op);
				result=Math.sqrt(val);
				System.out.println("The adjacent side value will be : "+result);
				break;
			}
			case 3:
			{
				System.out.print("Enter the hypotenuse side value :");
				double hy=sc.nextDouble();
				System.out.print("Enter the adjacent side value :");
				double ad=sc.nextDouble();
				double val=(hy*hy)-(ad*ad);
				result=Math.sqrt(val);
				System.out.println("The opposite side value will be : "+result);
				break;
			}
			default:
			{
				System.out.println("Invalid choice");
			}

		}

	}
}