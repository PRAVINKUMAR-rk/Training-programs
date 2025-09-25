import java.util.*;
class MaxCount
{
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the number of elements in the array : ");
		int n=sc.nextInt();
		long[]arr=new long[n];
		System.out.print("Enter the elements in the array one by one : ");
		for(int i=0;i<n;i++)
		{
			arr[i]=sc.nextLong();
		}
		long answer=count(getMax(arr));
		System.out.println(answer);
	}
	public static long getMax(long[]arr)
	{
		long max=0;
		for(int i=1;i<arr.length;i++)
		{
			if(max<=arr[i])
			{
				max=arr[i];
			}
		}
		return max;		
	}
	public static long count(long n)
	{
		long res=0;
		while(n>0)
		{
			res++;
			n=n/10;
		}
		return res;
	}
}