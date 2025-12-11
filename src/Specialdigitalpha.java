z//count of digit is3
//count of numeric is10
//count of special char is1

public class Specialdigitalpha {

	public static void main(String[] args) {		
     String str ="Auto@123mation";
    int special_character=0;
    int countdifit=0;
    int countnumeric=0;
for(int i=0;i<=str.length()-1;i++)  {
	 char s= str.charAt(i);
	 System.out.print(s);
	 if(Character.isDigit(s)) {
		 countdifit++;
	 }
	 else if(Character.isLetter(s)){
		 countnumeric++;
	 }
	 else{
		 special_character++;
	 }
}
System.out.println("count of digit is" +countdifit );
System.out.println("count of numeric is" + countnumeric);
System.out.println("count of special char is" +special_character );


	}

}

