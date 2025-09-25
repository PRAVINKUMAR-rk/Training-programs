import java.util.*;

class Generics 
{
   	public static void main(String[] args) 
	{
        	Scanner sc = new Scanner(System.in);
        	ArrayList<Number> arr = new ArrayList<>();

        	System.out.print("Enter the numbers (Enter 0 to stop): ");
        	boolean flag = true;
        	int i = 0;

        	while (flag) 
		{
            		if (sc.hasNextInt()) 
			{
                		int num = sc.nextInt();
                		arr.add(num);
                		if (num == 0) 
				{
					flag = false; 
				} 
            		} 
			else if (sc.hasNextDouble()) 
			{
                		double num = sc.nextDouble();
               			 arr.add((int) num);
            		} 
			else if (sc.hasNextLong()) 
			{
                		long num = sc.nextLong();
                		arr.add((int) num);
            		} 
			else 
			{
                		System.out.println("Invalid input, try again...");
                		sc.next();
            		}
        	}

        	System.out.println("ArrayList created successfully: " + arr);
       		System.out.println("Select an option:");
        	System.out.print("1 -> Contains method\n2 -> Contains All method\n3 -> Contains Any method\nChoose: ");
        	int n = sc.nextInt();

        	switch (n) 
		{
            		case 1: 
			{
                		System.out.print("Enter the number you want to check: ");
                		int val = sc.nextInt();
                		boolean res = contains(arr, val);
                		System.out.println(res ? "The given element exists in the arraylist." : "The given element does not exist.");
                		break;
            		}
            		case 2: 
			{
                		ArrayList<Number> li = new ArrayList<>();
                		System.out.print("Enter numbers to check (Enter 0 to stop): ");
                		collectNumbers(sc, li);
                		boolean res = containsAll(arr, li);
                		System.out.println(res ? "All elements exist in the arraylist." : "Not all elements exist.");
                		break;
           		}
            		case 3: 
			{
            	    		ArrayList<Number> li = new ArrayList<>();
                		System.out.print("Enter numbers to check (Enter 0 to stop): ");
                		collectNumbers(sc, li);
                		boolean res = containsAny(arr, li);
                		System.out.println(res ? "At least one element exists in the arraylist." : "None of the elements exist.");
                		break;
            		}
            		default:
                		System.out.println("Invalid option.");
        	}
        	sc.close();
    }

    
    	public static void collectNumbers(Scanner sc, List<Number> li) 
	{
        	boolean ind = true;
        	while (ind) 
		{
            		if (sc.hasNextInt()) 
			{
                		int num = sc.nextInt();
                		if (num == 0) break;
                		li.add(num);
            		} else if (sc.hasNextDouble()) 
			{
                		double num = sc.nextDouble();
                		li.add((int) num);
            		} else if (sc.hasNextLong()) 
			{
                		long num = sc.nextLong();
                		li.add((int) num);
            		} else 
			{
                		System.out.println("Invalid input, try again...");
                		sc.next();
            		}
        	}
        	System.out.println("List collected: " + li);
    	}

    
    	public static boolean contains(List<Number> li, int num) 
	{
        	for(Number n:li)
		{
			int val=n.intValue();
			if(num==val)
			{
				return true;
			}
		}
		return false;
    	}
	
    
    	public static boolean containsAll(List<Number> arr, List<Number> li) 
	{
        	for(Number n:li)
		{
			int val=n.intValue();
			if(!arr.contains(val))
			{
				return false;
			}
		}
		return true;
    	}

    
    	public static boolean containsAny(List<Number> arr, List<Number> li) 
	{
        	for (Number num : li) 
		{
            		if (arr.contains(num)) 
			{
				return true;
			}
        	}
        	return false;
    	}
}
