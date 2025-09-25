import java.util.*;
class Method
{
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of the array : ");
        int n=sc.nextInt();
        int[]arr=new int[n];
        System.out.print("Enter the elements of the array : ");
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        System.out.println("Please select the anyone of the following services you need ");
	    boolean flag=true;
	    while(flag)
	    {
	        System.out.println("For Searching enter->1 \n For Sorting enter -> 2 \n For Displaying the elements enter -> 3");
          int val=sc.nextInt();
          switch(val)
          {
            case 1:
            {
                System.out.println("From the following searching methods which type of searching did you prefer ");
                System.out.println("For Linear Search enter ->1 \n For Binary Search enter ->2 \n For Interpolation Search enter -> 3 \n For Hashing Search enter -> 4");
                int s1=sc.nextInt();
                System.out.print("Enter the element to be search : ");
                int tar=sc.nextInt();
                int found=0;
                switch(s1)
                {
                  case 1:
                  {
                    System.out.println("***Element to be searched using Linear Searching***");
                    found=linearSearch(arr,tar);
                    break;
                  }
                  case 2:
                  {
                    System.out.println("***Element to be searched using Binary Searching***");
                    found=binarySearch(arr,0,arr.length-1,tar);
                    break;
                  }
                  case 3:
                  {
                    System.out.println("***Element to be searched using Interpolation Searching***");
                    found=interpolationSearch(arr,0,arr.length-1,tar);
                    break;
                  }
                  case 4:
                  {
                    System.out.println("***Element to be searched using Hash Searching***");
                    System.out.println("Please wait the elements are mapping to the hash table");
		    @SuppressWarnings("unchecked")
                    LinkedList<Pair>[] list=new LinkedList[10];
                    for(int i=0;i<list.length;i++)
                    {
                        list[i]=new LinkedList<>();
                    }
                    for(int i=0;i<arr.length;i++)
                    {
                        int num=arr[i];
                        int ind=num%10;
                        list[ind].add(new Pair(num,i));
                    }
                    found=hashSearch(list,tar);
                    break;
                  }
                  default:
                  {
                    System.out.println("You will be redirected to the main menu......");
                    break;
                  }
                }
                if(found==-1)
                {
                    System.out.println("The element is not existed...");
                }
                else
                {
                    System.out.println("The element existed at the position of : "+found);
                }
                break;
            }
            case 2:
            {
              System.out.println("From the following sorting methods which type of sorting did you prefer ");
              System.out.println("For Bubble Sort enter ->1 \n For Selection Sort enter ->2 \n For Insertion Sort enter -> 3 \n For Merge sort enter -> 4 \n For Quick Sort enter -> 5 \n For Dual Pivot method sort enter -> 6 ");
              int s1=sc.nextInt();
              switch(s1)
              {
                  case 1:
                  {
                    System.out.println("***Element are sorting using Bubble Sort***");
		    bubbleSort(arr);
		    printArray(arr);
                    break;
                  }
                  case 2:
                  {
                    System.out.println("***Element are sorting using Selection Sort***");
		    selectionSort(arr);
		    printArray(arr);
                    break;
                  }
                  case 3:
                  {
                    System.out.println("***Element are sorting using Insertion Sort***");
		    insertionSort(arr,1,arr.length-1);
		    printArray(arr);
                    break;
                  }
                  case 4:
                  {
                    System.out.println("***Element are sorting using Merge Sort***");
		    mergeSort(arr,0,arr.length-1);
		    printArray(arr);
                    break;
                  }
                  case 5:
                  {
                    System.out.println("***Element are sorting using Quick Sort***");
                    System.out.println("The array elements are sorting.....Please wait");
                    quickSort(arr,0,arr.length-1);
                    System.out.println("The sorted elements are followingly..");
                    for(int i=0;i<arr.length;i++)
                    {
                        System.out.print(arr[i]+" ");
                    }
                    break;
                  }
		  case 6:
		  {
			System.out.println("***Elements are sorting using Dual Pivot method***");
			System.out.println("The array elements are sorting.....Please wait");
			dualPivot(arr,0,arr.length-1);
			System.out.println("The array elements are followingly..");
			for(int i=0;i<arr.length;i++)
			{
				System.out.print(arr[i]+" ");
			}
			break;
		  }
                  default:
                  {
                    System.out.println("You will be redirected to the main menu......");
                    break;
                  }
              }
              break;
            }
            case 3:
            {
              System.out.println("The elements are displayed in a following manner.....");
              break;
            }
          }
          System.out.print("If you want to continue enter -> 1 or if you want to exit enter -> 2");
          byte next=sc.nextByte();
          if(next==2)
          {
              System.out.println("Thank you ...Program terminating");
              flag=false;
          }
	    }
    }
    public static int linearSearch(int[]arr,int tar)
    {
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==tar)
            {
                return i;
            }
        }
        return -1;
    }
    public static int binarySearch(int[]arr,int l,int r,int tar)
    {
        while(l<=r)
        {
            int mid=l+(r-l)/2;
            if(arr[mid]==tar)
            {
               return mid;
            }
            else if(arr[mid]>tar)
            {
                r=mid-1;
            }
            else
            {
                l=mid+1;
            }
        }
        return -1;
    }
    public static int interpolationSearch(int[]arr,int l,int r,int tar)
    {
        if(l<r && arr[l]!=arr[r])
        {
            int pos=l+((r-l)*(tar-arr[l])/(arr[r]-arr[l]));
	    if(arr[pos]==tar)
            {
                return pos;
            }
            else if(arr[pos]>tar)
            {
                return interpolationSearch(arr,l,pos-1,tar);
            }
            else
            {
                return interpolationSearch(arr,pos+1,r,tar);
            }
        }
        return -1;
    }
    public static int hashSearch(LinkedList<Pair>[]list,int tar)
    {
        int ind=tar%10;
            for(Pair p:list[ind])
            {
                if(p.value==tar)
                {
                    return p.index;
                }
            }
        
        return -1;
    }
	public static void bubbleSort(int[]arr)
	{
		int n=arr.length-1;
		while(n>0)
		{
			for(int j=0;j<n;j++)
			{
				if(arr[j]>arr[j+1])
				{
					swap(arr,j,j+1);
				}
			}
			n--;
		}
	}
	public static void selectionSort(int[]arr)
	{
		for(int i=0;i<arr.length-1;i++)
		{
			int min=i;
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[j]<arr[min])
				{
					min=j;
				}
			}
			if(arr[min]<arr[i])
			{
				swap(arr,i,min);
			}
		}
	}
	public static void insertionSort(int[]arr,int l,int r)
	{
		for(int i=l;i<=r;i++)
		{
			int k1=arr[i];
			if(k1<arr[i-1])
			{
				arr[i]=arr[i-1];
				arr[i-1]=k1;
				int j=i;
				while(j>0)
				{
					int k2=arr[j];
					if(k2<arr[j-1])
					{
						arr[j]=arr[j-1];
						arr[j-1]=k2;
					}
					j--;
				}
			}
		}
	}
	public static void mergeSort(int[]arr,int l,int r)
	{
		if(l<r)
		{
			int mid=(l+r)/2;
			mergeSort(arr,l,mid);
			mergeSort(arr,mid+1,r);
			merge(arr,l,mid,r);
		}
	}
	public static void merge(int[]arr,int l,int mid,int r)
	{
		int a1=mid-l+1;
		int a2=r-mid;
		int[]left=new int[a1];
		int[]right=new int[a2];
		for(int i=0;i<a1;i++)
		{
			left[i]=arr[l+i];
		}
		for(int j=0;j<a2;j++)
		{
			right[j]=arr[mid+1+j];
		}
		int i=0;
		int j=0;
		int k=l;
		while(i<a1 && j<a2)
		{
			if(left[i]<right[i])
			{
				arr[i]=left[i];
				i++;
			}
			else
			{
				arr[i]=right[i];
				j++;
			}
		}
		while(i<a1)
		{
			arr[k]=left[i];
			i++;
			k++;
		}
		while(j<a2)
		{
			arr[k]=right[j];
			j++;
			k++;
		}
	}
    public static void quickSort(int[]arr,int l,int r)
    {
	if(l<r)
	{
		int p=part1(arr,l,r);
		quickSort(arr,l,p-1);
		quickSort(arr,p+1,r);
	}
    }
    public static int part1(int[]arr,int l,int r)
    {
	int pivot=arr[r];
	int i=l-1;
	for(int j=l;j<r;j++)
	{
		if(arr[j]<pivot)
		{
			i++;
			swap(arr,i,j);
		}
	}
	swap(arr,i+1,r);
	return i+1;
    }
    public static void dualPivot(int[]arr,int l,int r)
    {
        if(l<r)
        {
            int[] pivot=part2(arr, l , r);
            dualPivot(arr,l,pivot[0]-1);
            dualPivot(arr,pivot[0]+1,pivot[1]-1);
            dualPivot(arr,pivot[1]+1,r);
        }
    }
    public static int[] part2(int[]arr,int l,int r)
    {
        if(arr[l]>arr[r])
        {
            swap(arr,l,r);
        }
        int p1=arr[l];
        int p2=arr[r];
        int i=l+1;
        int j=l+1;
        int k=r-1;
        while(j<=k)
        {
            if(arr[j]<p1)
            {
                swap(arr,i++,j++);
            }
            else if(arr[j]>p2)
            {
                swap(arr,j,k--);
            }
            else
            {
                j++;    
            }
        }
        swap(arr,l,--i);
        swap(arr,r,++k);
        return new int[]{i,k};
        
    }
    public static void swap(int[]arr,int i,int j)
    {
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
	public static void printArray(int[]arr)
	{
		for(int i=0;i<arr.length;i++)
		{
			System.out.print(arr[i]+" ");
		}
		System.out.println();
	}
}
class Pair
{
    int value,index;
    Pair(int value,int index)
    {
        this.value=value;
        this.index=index;
    }
}