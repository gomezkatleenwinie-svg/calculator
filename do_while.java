package DO_WHILE;
import java.util.Scanner;
public class do_while {
	 static Scanner selected = new Scanner (System.in);
	public static void main(String[] args) {
		
		int select;
		char coun;
		
		do {
			
			System.out.println("-----welcome to my system-----");
			System.out.println("1.multiplication ");
			System.out.println("2.Addition");
			System.out.println("3.subtraction");
			System.out.println("4.division");
			System.out.println("5.modulus");
			 System.out.println("6. Exit");
			System.out.print("select from number 1 - 5: ");
			select = selected.nextInt();
			
			  switch(select){
			  
			  case 1:
				  multiplication();
				  break;
				  
			  case 2:
				  Addition();
				  break;
				  
			  case 3:
				  subtraction();
				  break;
			  case 4:
				  division();
				  break;
				  
			  case 5:
				  modulus();
				  break;
			  case 6: 
				  System.out.println("exit");
				  default:
					  System.out.println("invalid choise select again ");
				
				
			}
			  System.out.println("Do you want to choose again? : Y or N : ");
			  coun = selected.next().charAt(0);
			  
		} while (coun == 'y' || coun == 'Y');
		 System.out.println("Thank you for using the calculator!");
	        selected.close();
	}
		
		public static void multiplication() {
			
		System.out.println ("num1: ");
		int num1 = selected.nextInt();
		
		System.out.println ("num2: ");
		int num2= selected.nextInt();
		
	int input = num1 * num2;
	 System.out.print(num1 + "*" + num2 + "=" + input);
	}
		public static void  Addition() {
			
			System.out.println ("num1: ");
			int num1 = selected.nextInt();
			
			System.out.println ("num2: ");
			int num2= selected.nextInt();
			
			int input = num1 +  num2;
			System.out.println(num1 + "+" + num2 + "=" +input);
			
			
		}
		public static void subtraction() {
			
			System.out.print ("num1: ");
			int num1 = selected.nextInt();
			
			System.out.print("num2: ");
			int num2= selected.nextInt();
			
			int input = num1 -  num2;
			System.out.println(num1 + "-" + num2 + "=" +input);
		}
		 public static void division() {
			 System.out.print("num1: ");
				int num1 = selected.nextInt();
				
				System.out.print("num2: ");
				int num2= selected.nextInt();
				
				int input = num1 /  num2;
				System.out.println(num1 + "/" + num2 + "=" +input);
			 
		 }
		 
		 public static void modulus() {
			
					
					System.out.print("num1: ");
					int num1 = selected.nextInt();
					
					System.out.print("num2: ");
					int num2= selected.nextInt();
					
					int input = num1 %  num2;
					System.out.println(num1 + "%" + num2 + "=" +input);
		 
	
	}
}
