import java.util.*;

class StringOperation 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the string array: ");
        int n = sc.nextInt();
        sc.nextLine(); 

        String[] arr = new String[n];

        System.out.println("Enter " + n + " strings:");
        for (int i = 0; i < n; i++) 
	{
            arr[i] = sc.nextLine();
        }

        sort(arr);
        System.out.println("The string elements are sorted successfully.");
        printArray(arr);
        
        sc.close(); 
    }

    public static void sort(String[] arr) 
    {
        for (int i = 0; i < arr.length - 1; i++) 
	{
            for (int j = i + 1; j < arr.length; j++) 
	    {
                if (arr[i].compareTo(arr[j]) > 0) 
		{
                    
                    String temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }

    public static void printArray(String[] arr) 
    {
        for (String s : arr) 
	{
            System.out.print(s + " ");
        }
        System.out.println(); 
    }
}
