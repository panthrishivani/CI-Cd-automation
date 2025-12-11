
public class fabonacci {
		public static void main(String[] args) {
//			0 1 1 2 3 5 8 13
			 int a=0;
			 int b=1;
			 int c=0;
			 System.out.print("a:"  +a +" "  +b+ "  ");
			 
//			 for(int i=1;i<=10-2;i++) 
			 for(int i=1;i<=10;i++){
				  c=a+b;
				 System.out.print(c+  "   ");
			 a=b;
			 b=c;
			 }	

		}

}
