import java.util.*;
class Stack <T>
{
	
	public T[] arr;
	int curSize=0;
	int defaultSize=5;
	@SuppressWarnings("unchecked")
	Stack()
	{
		arr=(T[])new Object[defaultSize];
	}
	public void push(T val)
	{
		if(curSize==arr.length)
		{
			int newSize=curSize+5;
			@SuppressWarnings("unchecked")
			T[] newArr=(T[])new Object[newSize];
			for(int i=0;i<arr.length;i++)
			{
				newArr[i]=arr[i];
			}
			arr=newArr;
		}
		arr[curSize]=val;
		System.out.println("Added Element : "+val);
		curSize++;
	}

	public void pop()
	{
		try
		{
			System.out.println("Popped Element : "+arr[curSize-1]);
			arr[curSize-1]=null;
			curSize--;
		}
		catch(Exception e)
		{
			System.out.println("Error Message is : "+e.getMessage());
		}
	}
	public void peek()
	{
		try
		{
			System.out.println("The element at the top of the stack is : "+arr[curSize-1]);
		}
		catch(Exception e)
		{
			System.out.println("Error Message is : "+e.getMessage());
		}
	}
	public void print()
	{
		try
		{
			int i=0;
			for(i=0;i<arr.length;i++)
			{
				System.out.print(arr[i]+" ");
			}
			System.out.println();
		}
		catch(Exception e)
		{
			System.out.println("Error Message is : "+e.getMessage());
		}
	}

	public int size()
	{
		if(curSize==arr.length && arr[curSize-1]!=null)
		{
			return curSize;
		}
		else
		{
			int i=0;
			while(arr[i]!=null)
			{
				i++;
			}
			return i;
		}
	}
	public int length()
	{
		return arr.length;
	}


}
class CustomizedStackClass
{
	public static void main(String[]args)
	{
		Stack<Integer> s=new Stack<>();
		s.push(1);
		s.push(2);
		s.peek();
		s.pop();
		s.pop();
		s.pop();
		s.push(8);
		s.push(9);
		s.push(10);
		//s.push(11);
		System.out.println("The size of the stack will be : "+s.size());
		//System.out.println("The original size of the stack will  be :"+s.length());
	}
}






































