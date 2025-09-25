import java.util.*;
class Grading
{
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter your mark to find your grade : ");
		double m=sc.nextDouble();
		String str="";
		if(m>=0 && m<=100)
		{
			if(m>90 && m<=100)
			{
				str+="Your grade is A";
			}
			else if(m>80 && m<=90)
			{
				str+="Your grade is B";
			}
			else if(m>70 && m<=80)
			{
				str+="Your grade is C";
			}
			else if(m>60 && m<=70)
			{
				str+="Your grade is D";
			}
			else if(m>50 && m<=60)
			{
				str+="Your grade is E";
			}
			else
			{
				str+="**Sorry You have not yet passed**";
			}

		}
		else
		{
			str+="You entered a invalid number program terminated...";
		}
		System.out.println(str);
	}
}