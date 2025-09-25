import java.util.*;

class Hotel 
{
    int no;
    String name;
    int qty;
    double price;

    public Hotel(int no, String name, int qty, double price) 
    {
        this.no = no;
        this.name = name;
        this.qty = qty;
        this.price = price;
    }

    public int getNo() 
    {
        return no;
    }

    public String getName() 
    {
        return name;
    }

    public int getQty() 
    {
        return qty;
    }

    public double getPrice() 
    {
        return price;
    }

    public void setQty(int qty) 
    {
        this.qty += qty; 
    }
}

class AdLoop
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        Map<Integer, Hotel> mp = new HashMap<>();
        mp.put(11, new Hotel(11, "Chicken Rice", 0, 120));
        mp.put(12, new Hotel(12, "Chicken Biriyani", 0, 100));
        mp.put(13, new Hotel(13, "Parotta", 0, 20));
        mp.put(14, new Hotel(14, "Chicken Kothu Parotta", 0, 150));
        mp.put(15, new Hotel(15, "Grilled Chicken", 0, 250));

        System.out.println("Please give me a rating for your previous 5 orders!!");
        int[] arr = new int[5];
        for (int i = 0; i < 5; i++) 
        {
            arr[i] = sc.nextInt();
        }
	System.out.println("-------------------MENU CARD-----------------------");
	System.out.println("Chicken Rice -> enter 11");
	System.out.println("Chicken Biriyani -> enter 12");
	System.out.println("Parotta -> enter 13");
	System.out.println("Chicken Kothu Parotta -> enter 14");
	System.out.println("Grilled Chicken -> enter 15");
	System.out.println("---------------------------------------------------");
	boolean flag = true;
        while (flag) 
	{
            System.out.print("Please Select the dishes you want from the above menu: ");
            int num = sc.nextInt();
            if (mp.containsKey(num)) 
	    {
                System.out.println("Enter the quantity: ");
                int qty = sc.nextInt();
                mp.get(num).setQty(qty);
            } 
	    else 
	    {
                System.out.println("You entered an invalid key. Program terminating...");
                flag = false;
            }
            System.out.println("If you want to add more items, enter 1. Otherwise, enter 0.");
            int val = sc.nextInt();
            if (val == 0) 
	    {
                flag = false;
            }
        }

        double result = 0;
        System.out.println("\nYour Selected Dishes");
        System.out.println("---------------------------------------------");
        System.out.printf("%-20s %-10s %-10s\n", "Dish Name", "Quantity", "Amount");
        System.out.println("---------------------------------------------");
        for (Hotel h : mp.values()) 
	{
            if (h.getQty() > 0) 
	    {
                double amt = h.getQty() * h.getPrice();
                result += amt;
                System.out.printf("%-20s %-10d %-10.2f\n", h.getName(), h.getQty(), amt);
            }
        }
        System.out.println("---------------------------------------------");
        System.out.printf("The total amount will be: %.2f\n", result);
        
        System.out.println("Thank you for your order!");

        sc.close();
    }
}
