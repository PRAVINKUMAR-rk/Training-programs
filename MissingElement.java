import java.util.*;
class MissingElement
{
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of the array : ");
		int n=sc.nextInt();
		int[]arr=new int[n];
		System.out.print("Enter the elements of the array : ");
		for(int i=0;i<n;i++)
		{
			arr[i]=sc.nextInt();
		}
		Arrays.sort(arr);
		int st=arr[0];
		int en=arr[n-1];
		int j=0;
		for(int i=st;i<en;i++)
		{
			if(arr[j]==i)
			{
				j++;
			}
			else
			{
				System.out.print(i+" ");			
			}
		}
	}
}