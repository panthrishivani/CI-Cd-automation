
public class Charctercounttest {

	public static void main(String[] args) {
 String str = "Automation done by Shivani";
//  find out the count of a and o;
 int countA=0;
 int countO=0;
 str= str.toLowerCase();
for(int i=0;i<=str.length()-1;i++) {
	 char ch =str.charAt(i);
	 if(ch=='a') {
		 countA++;
	 }
	 else if(ch=='o') {
		 countO++;
	 }
	 
	 
}
 
System.out.print("count of a is:"+ countA + "and count of o is :" + countO);


 
	}
	

}
