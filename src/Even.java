import java.util.Scanner;

public class Even {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		 System.out.println("Enter any Nymber to check:");
//		 String userNum = sc.nextLine();
//		 String name = sc.nextLine();

		    // Numerical input
		    int userNum = sc.nextInt();

		
     if(userNum%2==0) {
    	 System.out.println("Given number is Even:"  +userNum);
     }
    else {
    		 System.out.println("Given number is odd:"  +userNum); 
    	 }
     }
	}



