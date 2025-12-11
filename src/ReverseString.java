//
//public class ReverseString {
//	public static void main(String[] args) {
//		String str="S h i v a  n    i";
//		System.out.println("Here is your Original string:"+str);
//		for(int i=str.length()-1;i>=0;i--) {
//            System.out.print(str.charAt(i));
//
//
//		}
//		
//		
//		
//		
//	}
//	
//
//}
public class ReverseString{
	public static void main() {
		String str ="shivani";
		String rev="";
		for(int i=str.length()-1;i>=0;i--) {
			rev=rev+str.charAt(i);
		}
		System.out.print(rev);
	}
}
