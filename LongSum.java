import java.util.*;
class LongSum
{
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the number  to manipulate : ");
		long n=sc.nextLong();
		while(n>9)
		{
			n=sum(n);
		}
		System.out.println(n);

	}
	public static long sum(long n)
	{
		long sum=0;
		while(n>0)
		{
			long r=n%10;
			sum+=r;
			n=n/10;
		}
		return sum;
	}
}