import java.util.*;
class MergeList
{
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		List<Integer>l1=new ArrayList<>();
		List<Integer>l2=new ArrayList<>();
		System.out.println("Enter the elements of List 1 (To Stop enter -1) : ");
		CollectElements(sc,l1);
		System.out.println("Elements are added to the list 1 successfully....");
		System.out.println("Enter the elements of List 2 (To Stop enter -1) : ");
		CollectElements(sc,l2);
		System.out.println("Elements are added to the list 2 successfully....");
		HashSet<Integer>res=mergeTwoList(l1,l2);
		System.out.println("The final list will be as follows....");
		for(int val:res)
		{
			System.out.print(val+" ");
		}
		
	}
	public static void CollectElements(Scanner sc,List<Integer>li)
	{
		boolean flag=true;
		while(flag)
		{
			int val=sc.nextInt();
			if(val==-1)
			{
				flag=false;
			}
			else
			{
				li.add(val);
			}
		}
	}
	public static HashSet<Integer> mergeTwoList(List<Integer>l1,List<Integer>l2)
	{
		HashSet<Integer>hs=new HashSet<>();
		addElements(hs,l1);
		addElements(hs,l2);
		return hs;
		
	}
	public static void addElements(HashSet<Integer>hs,List<Integer>li)
	{
		for(int val:li)
		{
			hs.add(val);
		}
	}
}