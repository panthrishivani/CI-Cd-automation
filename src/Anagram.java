import java.util.Arrays;

public class Anagram {

	public static void main(String[] args) {
       String str1="Listenm";
       String str2="slient";

       char[] a = str1.toLowerCase().toCharArray();
       char[] b = str2.toLowerCase().toCharArray();
       Arrays.sort(a);
       Arrays.sort(b);
       if(Arrays.equals(a, b)) {
           System.out.println("anagram");
       }
           else
           {
               System.out.println("not");
           }

    	   
       }
       


          
//       String a=str1.toLowerCase();
//       String b=str2.toLowerCase();




	}


