package Pattern;

public class sagar {

	public static void main(String[] args) {
//		*++++
//		**+++
//		*++
//		**+
//		***
		for(int i=0;i<2;i++) {
			for(int j=0;j<=i;j++) {
				System.out.print("*");
			}
			for(int k=0;k<i+3;k++) {
			
			System.out.print("+");
			}
			System.out.println();
		}
	
		for(int i=0;i<3;i++) {
			for(int j=0;j<=i;j++) {
				System.out.print("*");
			}
			for(int k=0;k<2-i;k++) {
			
			System.out.print("+");
			}
			System.out.println();
		}
			System.out.println(" ");
	}

}
