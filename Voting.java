import java.util.*;
class Voting
{
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter your age : ");
		int a=sc.nextInt();
		String result=(a>18)?"Congratulations!! You are eligible for voting...":"Sorry.. You are not eligible for voting...";
		System.out.println(result);
	}
}