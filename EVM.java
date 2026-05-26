import java.util.Scanner;
class EVM
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int bjp = 0, cng = 0, ss= 0, aap= 0,mns = 0, nota= 0;
		System.out.println();
		System.out.println("    Welcome      ");
		System.out.println();
		System.out.println("Enter the population");
		int population = sc.nextInt();
		for (int i =1;i<=population ;i++ ) 
		{
			System.out.println();
			System.out.println("***List of all Parties");
			System.out.println("1.BJP");
			System.out.println("2.CONGRESS");
			System.out.println("3.SHIV SENA");
			System.out.println("4.AAP");
			System.out.println("5.MNS");
			System.out.println("6.NOTA");
			System.out.println();
			System.out.println("Enter the options: ");
			int opt = sc.nextInt();

			if (opt>=1 && opt<=6) 
			{
				if (opt==1) 
				{
					bjp++;
					System.out.println("Ache din aayenge");
				}
				if (opt==2) 
				{
					cng++;
					System.out.println("Bhaarat todo");
				}
				if (opt==3)
				{
					ss++;
					System.out.println("Hum hai asli sena");
				}
				if (opt==4) 
				{
					aap++;
					System.out.println("Mujhe aazad karo");
				}
				if (opt==5) 
				{
					mns++;
					System.out.println("Jay Maharashtra");
				}
				if (opt==6) 
				{
					nota++;
					System.out.println("You are an educated person");
				}
				if(!(opt>=1 && opt <=6))
				{
					i--;
					System.out.println("Invalid Options ");
				}
			}
			if (bjp>=cng && bjp>=ss && bjp>=aap && bjp>=mns && bjp>=nota) 
				{
					System.out.println("BJP HAS WON THE ELECTION BY "+ bjp +" VOTES");
					return;
				}
				if (cng>=bjp && cng>=ss && cng>=aap && cng>=mns && cng>=nota) 
				{
					System.out.println("CONGRESS HAS WON THE ELECTION BY "+ cng +" VOTES");
					return;
				}
				if (ss>=cng && ss>=bjp && ss>=aap && ss>=mns && ss>=nota) 
				{
					System.out.println("SHIV SENA HAS WON THE ELECTION BY "+ ss +" VOTES");
					return;
				}
				if (aap>=cng && aap>=ss && aap>=bjp && aap>=mns && aap>=nota) 
				{
					System.out.println("AAP HAS WON THE ELECTION BY "+ aap +" VOTES");
					return;
				}
				if (mns>=cng && mns>=ss && mns>=aap && mns>=bjp && mns>=nota) 
				{
					System.out.println("MANASE HAS WON THE ELECTION BY "+ mns +" VOTES");
					return;
				}
				if (nota>=cng && nota>=ss && nota>=aap && nota>=mns && nota>=bjp) 
				{
					System.out.println("NOTA HAS WON THE ELECTION BY "+ nota +" VOTES");
					return;
				}

		}
	}
}