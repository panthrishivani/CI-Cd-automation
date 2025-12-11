package Pattern;

public class Combination {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		*
//		* *
//		* * *
//		* * 
//	    *
	    int num=5;
		for(int i=0;i<=num;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println("");
		}
		for(int i=0;i<=num;i++) {
			for(int j=0;j<=num-i;j++) {
				System.out.print("*");
			}
			System.out.println("");
			
		}


	}

}
