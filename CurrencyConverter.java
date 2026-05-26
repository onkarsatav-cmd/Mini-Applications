import java.util.Scanner;
class CurrencyConverter
{
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("CurrencyConverter");
		System.out.println("Enter the amount in INR : ");
		float inr = sc.nextFloat();

		System.out.println("*****List of Currency******");
		System.out.println("1.USD");
		System.out.println("2.EUR");
		System.out.println("3.GBP");
		System.out.println("4.PKR");
		System.out.println("5.SGD");
		System.out.println("6.AED");

		System.out.print("Enter the Currency: ");
		String curr = sc.next().toUpperCase();

		float conCurr= 0;

		if (curr.equals("USD")) {
			conCurr = inr/86.56f;
			System.out.println(inr + " INR = " + conCurr + " USD");
		}
		else if (curr.equals("EUR")) {
			conCurr = inr/90.25f;
			System.out.println(inr + " INR " + conCurr + " EUR");
		}
		else if (curr.equals("GBP")) {
			conCurr = inr/0.0092f;
			System.out.println(inr + " INR " + conCurr + " GBP");
		}
		else if (curr.equals("PKR")) {
			conCurr = inr/3.219f;
			System.out.println(inr + " INR" + conCurr + " PKR");
		}
		else if (curr.equals("SGD")) {
			conCurr = inr/0.0156f;
			System.out.println(inr + " INR" + conCurr + " SGD");
		}
		else if (curr.equals("AED")) {
			conCurr = inr/0.042f;
			System.out.println(inr + " INR" + conCurr + " AED");
		}

		else{
			System.out.println("Invalid Options");
		}
	}
}