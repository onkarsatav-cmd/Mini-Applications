import java.util.*;
class Restaurant
{
	static String name;// null value
	static Long contact; //0
	static String address; //null
	static ArrayList<String> basket = new ArrayList<>();
	public static void main(String[] args)
	{
		Scanner sc= new Scanner(System.in);
		for (; ; )
		{
			System.out.println();
			System.out.println("       Restaurant");
			System.out.println();
			System.out.println("1.Create Account");
			System.out.println("2.Existing User");
			System.out.println();
			//input from user
			System.out.println("Enter an Option: ");
			int opt = sc.nextInt();
			System.out.println();
			switch (opt)
			{
			case 1: createAccount(sc); break;
			case 2: login(sc); break;
			default: System.out.println("Invalid Creadentials"); break;
			}
		}
	}
	public static void createAccount(Scanner sc)
	{
		System.out.println("         Registration");
		System.out.println();
		//input from user for craeting an account
		System.out.print("Name : ");
		name = sc.next();
		System.out.print("Phone No : ");
		contact = sc.nextLong();
		System.out.print("Address: ");
		sc.nextLine();
		address = sc.nextLine();
		System.out.println();
		System.out.println("Account created successfullly");
	}
	public static void login(Scanner sc)
	{
		if (name == null)
		{
			System.out.println("Create your account First");
			return; //callling method(main)
		}
		System.out.println();
		//creating password attempts for users
		for (int attempt=3;attempt>=1 ;attempt-- )
		{
			System.out.print("Username : ");
			String username= sc.next();
			System.out.print("Password : ");
			long phone = sc.nextLong();
			System.out.println();
			if (name.equals(username) && contact==phone)
			{
				homePage(sc);
			}
			else
			{
				System.out.println("Invalid Credentials");
				System.out.println("Attempt left are " +(attempt-1));
				System.out.println();
			}
		}
		System.out.println("Thank you!!!!!");
		System.exit(0);
	}
	public static void homePage(Scanner sc)
	{
		System.out.println("Home Page");
		System.out.println();
		System.out.println("1.Menu");
		System.out.println("2.Order");
		System.out.println("3.Table Booking");
		System.out.println("4.Logout");
		System.out.println();
		System.out.println("Enter an Option : ");
		int opt= sc.nextInt();

		switch (opt)
		{
		case 1: menu(sc);break;
		case 2: order(sc);break;
		case 3: tableBooking();break;
		case 4: System.out.println("Thank You and Visit Again");
				System.exit(0); break;
		default : System.out.println("Invalid Option");
		}
	}
	public static void menu(Scanner sc)
	{
		for (; ; )
		{
			System.out.println();
			System.out.println("     Menu");
			System.out.println("101 : Biryani = 350/-");
			System.out.println("102 : Chicken = 450/-");
			System.out.println("103 : Fried Rice = 450/-");
			System.out.println("104 : Exit");
			System.out.println();
			System.out.println("enter an option : ");
			int id =  sc.nextInt();
			switch(id)
			{
				case 101: 
				{
					basket.add("101 : Biryani = 350");
					System.out.println("Biryani is added inside the basket");
					break;
				}
				case 102: 
				{
					basket.add("102 : Chicken = 450");
					System.out.println("Chicken is added inside the basket");
					break;
				}
				case 103 : 
				{
					basket.add("103 : Fried Rice = 450");
					System.out.println("Fried Rice is added inside the basket");
					break;
				}
				case 104 :
				{
					return;
				}
				default:
				{
					System.out.println("Invalid Food Id");
					break;
				}
			}
		}

	}
	public static void order(Scanner sc)
	{
		System.out.println();
		System.out.println("        orders");
		System.out.println();
		if (basket.size() == 0)
		{
			System.out.println("Basket is empty add food items");
		}
		for (String foodItem : basket )
		{
			System.out.println(foodItem);
		}
		System.out.println();
		System.out.println("1.Cancel Order");
		System.out.println("2.Remove Food Items");
		System.out.println("3.Proceed to payment");
		System.out.println();
		int opt = sc.nextInt();
		System.out.println();
		switch (opt)
		{
			case 1:
			{
			System.out.println("Order Cancelled");
			basket.clear();
			}
			case 2: 
			{
				System.out.println("Enter FoodId : ");
				int foodId = sc.nextInt();
				removeFoodId(foodId);
				break;
			}
			case 3 : {
				billGenerate();
				break;
			}
		}
	}
	public static void removeFoodId(int foodId)
	{
		ArrayList<String> dupBasket = new ArrayList<>(basket);
		int index = 0;
		boolean flag = false;
		for (String foodItem : dupBasket )
		{
			String [] arr = foodItem.split(" ");
			if (arr[0].equals(foodId + " "))
			{
				dupBasket.remove(index);
				flag = true;
				System.out.println("Food item Removed");
			}
			index++;
		}
		if (!flag)
		{
			System.out.println("Food item Doesn't existe in Basket");
		}
		basket = dupBasket;
	}
	public static void tableBooking()
	{
		System.out.println();
		System.out.println("          Table Booking");
		System.out.println();
	}
	public static void billGenerate()
	{
		double totalBill = 0;
		for (String foodItem: basket)
		{
			String [] arr = foodItem.split(" ");
			totalBill = Double.parseDouble(arr[4]);
		}
		System.out.println("Total bill : "+ totalBill + " rs.");
	}
}