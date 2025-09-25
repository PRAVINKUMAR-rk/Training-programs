import java.util.*;
class MyArrayList
{
	Object[]arr;
	int size=0;
	int def_capacity=2;
	public MyArrayList()
	{
		arr=new Object[def_capacity];
	}
	


	public void add(Object a)
	{
		if(size==arr.length)
		{
			int capacity=arr.length+(arr.length>>1);
			Object[]newArr=new Object[capacity];
			for(int i=0;i<arr.length;i++)
			{
				newArr[i]=arr[i];
			}
			arr=newArr;
		}
		arr[size]=a;
		size++;
		System.out.println("Element added successfullly");
	}
	
	


	public int size()
	{
		return size;
	}



	public boolean contains(Object a)
	{
		for(int i=0;i<size;i++)
		{
			if(arr[i]==a)
			{
				return true;
			}
		}
		return false;
	}


	public boolean containsAll(Object[]a)
	{
		for(int i=0;i<a.length;i++)
		{
			boolean found=false;
			for(int j=0;j<size;j++)
			{
				if(a[i]==arr[j])
				{
					found=true;
					break;
				}
			}
			if(!found)
			{
				return false;
			}
		}
		return true;
	}


	public boolean containsAny(Object[]a)
	{
		for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<size;j++)
			{
				if(a[i]==arr[j])
				{
					return true;
				}
			}
		}
		return false;
	}


	public Object get(int ind)
	{
		if(ind<0 || ind>=size)
		{
			System.out.println("Array Index out bound....");
			return null;
		}
		return arr[ind];
	}

	public void print()
	{
		System.out.print("[");
		for(int i=0;i<size;i++)
		{
			System.out.print(arr[i]);
			if(i!=size-1)
			{
				System.out.print(", ");
			}
		}
		System.out.println("]");
		System.out.println();
	}

}

class Collections
{
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		MyArrayList li=new MyArrayList();
		li.add(10);
		li.add(20);
		li.add(30);
		li.print();
	}
}