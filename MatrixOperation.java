import java.util.*;
class MatrixOperation
{
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the size of the matrix : ");
		int n=sc.nextInt();
		int[][]arr=new int[n][n];
		System.out.print("Enter the matrix elements : ");
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<n;j++)
			{
				arr[i][j]=sc.nextInt();
			}
		}
		System.out.println("Select anyone from the following services");
		boolean next=true;
		while(next)
		{
			System.out.println("Matrix Addition -> 1 \n Matrix Substraction -> 2 \n Matrix Multiplication -> 3 \n Matrix Dot Product -> 4 \n Matrix Searching -> 5 				\n Matrix Vector Product -> 6");
			System.out.print("Enter your choice : ");
			int ch=sc.nextInt();
			switch(ch)
			{
				case 1:
				{
					System.out.println("Another array with same size of "+n+" * "+n+" will be created successfully.....");
					System.out.print("Enter the matrix elements one by one : ");
					int[][]arr2=new int[n][n];
					for(int i=0;i<n;i++)
					{
						for(int j=0;j<n;j++)
						{
							arr2[i][j]=sc.nextInt();
						}
					}
					int[][]res=new int[n][n];
					for(int i=0;i<n;i++)
					{
						for(int j=0;j<n;j++)
						{
							res[i][j]=arr[i][j]+arr2[i][j];
						}
					}
					System.out.println("Addition operation is successfully completed.. \n The resultant matrix will be ");
					printMatrix(res);
					break;
				}
				case 2:
				{
					System.out.println("Another array with same size of "+n+" * "+n+" will be created successfully.....");
					System.out.print("Enter the matrix elements one by one : ");
					int[][]arr2=new int[n][n];
					for(int i=0;i<n;i++)
					{
						for(int j=0;j<n;j++)
						{
							arr2[i][j]=sc.nextInt();
						}
					}
					int[][]res=new int[n][n];
					for(int i=0;i<n;i++)
					{
						for(int j=0;j<n;j++)
						{
							res[i][j]=arr[i][j]-arr2[i][j];
						}
					}
					System.out.println("Subtraction operation is successfully completed.. \n The resultant matrix will be ");
					printMatrix(res);
					break;
				}
				case 3:
				{
					System.out.println("Another array with same size of "+n+" * "+n+" will be created successfully.....");
					System.out.print("Enter the matrix elements one by one : ");
					int[][]arr2=new int[n][n];
					for(int i=0;i<n;i++)
					{
						for(int j=0;j<n;j++)
						{
							arr2[i][j]=sc.nextInt();
						}
					}
					int[][]res=new int[n][n];
					for(int i=0;i<n;i++)
					{
						for(int j=0;j<n;j++)
						{
							res[i][j]=arr[i][j]*arr2[i][j];
						}
					}
					System.out.println("Multiplication operation is successfully completed.. \n The resultant matrix will be ");
					printMatrix(res);
					break;
				}
				case 4:
				{
					System.out.println("Another array with same size of "+n+" * "+n+" will be created successfully.....");
					System.out.print("Enter the matrix elements one by one : ");
					int[][]arr2=new int[n][n];
					for(int i=0;i<n;i++)
					{
						for(int j=0;j<n;j++)
						{
							arr2[i][j]=sc.nextInt();
						}
					}
					int[][]res=new int[n][n];
					for(int i=0;i<n;i++)
					{
						for(int j=0;j<n;j++)
						{
							for(int k=0;k<n;k++)
							{
								res[i][j]+=arr[i][k]*arr2[k][j];
							}
						}
					}
					System.out.println("Dot product will be performed successfully");
					printMatrix(res);
					break;
				}
				case 5:
				{
					System.out.println("For Linear Search type -> 1 \n For Adjacent Search type -> 2 \n For Advanced Search type -> 3");
					int type=sc.nextInt();
					switch(type)
					{
						case 1:
						{
							System.out.print("Enter the element to search : ");
							int tar=sc.nextInt();
							int[]ind=linearSearch(arr,tar);
							if(ind[0]!=-1 && ind[1]!=-1)
							{
								System.out.println("Element is existed at "+ind[0]+","+ind[1]);
							}
							else
							{
								System.out.println("Element is not existed!!");
							}
							break;
						}
						case 2:
						{
							System.out.print("Enter the 1st element : ");
							int tar1=sc.nextInt();
							boolean flag=true;
							int row=0;
							int col=0;
							int p1=tar1;
							while(flag)
							{
								int[]ind =linearSearch(arr,p1);
								if(ind[0]!=-1 && ind[1]!=-1)
								{
									flag=false;
									tar1=p1;
									row=ind[0];
									col=ind[1];
								}
								else
								{
									System.out.print("The entered element is not existed in the array kindly enter the various element : ");
									p1=sc.nextInt();
								}
							}
				
							flag=true;
							System.out.print("Enter the second element : ");
							int tar2=sc.nextInt();
							int p2=tar2;
							while(flag)
							{
								int[]ind =linearSearch(arr,p2);
								if(ind[0]!=-1 && ind[1]!=-1)
								{
									flag=false;
									tar2=p2;
								}
								else
								{
									System.out.print("The entered element is not existed in the array kindly enter the various element : ");
									p2=sc.nextInt();
								}
							}
							String com="Empty";
							String ans=adjacentSearch(arr,tar1,tar2,row,col);
							if(ans.equals(com))
							{
								System.out.print("The given two elements are not adjacent to each other");
							}
							else
							{
								System.out.print(ans);
							}
							break;
						}
						case 3:
						{
							System.out.print("Enter the 1st element : ");
							int tar1=sc.nextInt();
							boolean flag=true;
							int row=0;
							int col=0;
							int p1=tar1;
							while(flag)
							{
								int[]ind =linearSearch(arr,p1);
								if(ind[0]!=-1 && ind[1]!=-1)
								{
									flag=false;
									tar1=p1;
									row=ind[0];
									col=ind[1];
								}
								else
								{
									System.out.print("The entered element is not existed in the array kindly enter the various element : ");
									p1=sc.nextInt();
								}
							}
				
							flag=true;
							System.out.print("Enter the second element : ");
							int tar2=sc.nextInt();
							int p2=tar2;
							while(flag)
							{
								int[]ind =linearSearch(arr,p2);
								if(ind[0]!=-1 && ind[1]!=-1)
								{
									flag=false;
									tar2=p2;
								}
								else
								{
									System.out.print("The entered element is not existed in the array kindly enter the various element : ");
									p2=sc.nextInt();
								}
							}
							String ans=advancedSearch(arr,tar1,tar2,row,col);
							System.out.println(ans);
						}
					}
					break;
				}	
				
			}
			System.out.println("If you want to continue choose 1 otherwise choose 0 ");
			byte opt=sc.nextByte();
			if(opt==0)
			{
				next=false;
			}
		}
	}
	public static void printMatrix(int[][]arr)
	{
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
	}
	public static int[] linearSearch(int[][]arr,int tar)
	{
		int[]ind={-1,-1};
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				if(arr[i][j]==tar)
				{
					ind[0]=i;
					ind[1]=j;
					break;
				}
			}
		}
		return ind;
	}
	public static String adjacentSearch(int[][]arr,int tar1,int tar2,int i,int j)
	{
		StringBuilder res=new StringBuilder();
		int n=arr.length;
		if (j + 1 < n && arr[i][j + 1] == tar2) 
		{
        		res.append("Element exists in the rightward direction at position (").append(i).append(", ").append(j + 1).append(")\n");
    		}
    		if (j - 1 >= 0 && arr[i][j - 1] == tar2) 
		{
        		res.append("Element exists in the leftward direction at position (").append(i).append(", ").append(j - 1).append(")\n");
    		}
		return res.length() > 0 ? res.toString() : "No adjacent element found.";
	}
	public static String advancedSearch(int[][]arr,int tar1,int tar2,int i,int j)
	{
		int n=arr.length;
		StringBuilder res = new StringBuilder();
		if (i - 1 >= 0 && arr[i - 1][j] == tar2) 
		{
        		res.append("Element exists in the upward direction at position (").append(i - 1).append(", ").append(j).append(")\n");
    		}
    		if (i + 1 < n && arr[i + 1][j] == tar2) 
		{
        		res.append("Element exists in the downward direction at position (").append(i + 1).append(", ").append(j).append(")\n");
    		}
    		if (j + 1 < n && arr[i][j + 1] == tar2) 
		{
        		res.append("Element exists in the rightward direction at position (").append(i).append(", ").append(j + 1).append(")\n");
    		}
    		if (j - 1 >= 0 && arr[i][j - 1] == tar2) 
		{
        		res.append("Element exists in the leftward direction at position (").append(i).append(", ").append(j - 1).append(")\n");
    		}
		if(i+1<n && j+1<n && arr[i+1][j+1]==tar2)
		{
			res.append("Element exists in the downward right diagonal direction at position (").append(i+1).append(", ").append(j+1).append(")\n");
		}
		if(i-1>=0 && j-1>=0 && arr[i-1][j-1]==tar2)
		{
			res.append("Element exists in the upward left diagonal direction at position (").append(i-1).append(", ").append(j-1).append(")\n");
		}
		if(i-1>=0 && j+1<n && arr[i-1][j+1]==tar2)
		{
			res.append("Element exists in the upward right diagonal direction at position (").append(i-1).append(", ").append(j+1).append(")\n");
		}
		if(i+1<n && j-1>=0 && arr[i+1][j-1]==tar2)
		{
			res.append("Element exists in the upward right diagonal direction at position (").append(i-1).append(", ").append(j+1).append(")\n");
		}
    		return res.length() > 0 ? res.toString() : "No adjacent element found.";
	}		
}
	







































