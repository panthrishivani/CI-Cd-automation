

import java.util.HashSet;

public class hashset_Q {

	public static void main(String[] args) {
  String[] arr= {"apple","Banana","orange","apple","Banana","Mango"};
  HashSet <String> hs = new HashSet<>();
  for(int i=0;i<=arr.length-1;i++) {
  
  hs.add(arr[i]);
}
  System.out.println(hs);


	}

}
//*********************************************************
//package Pattern;
//
//import java.util.HashSet;
//
//public class anagram {
//
//	public static void main(String[] args) {
//  String[] arr= {"apple","Banana","orange","apple","Banana","Mango"};
//  HashSet <String> hs = new HashSet<>();
//  HashSet <String> dup = new HashSet<>();
//  for(String items :arr) {
//	  if(!hs.add(items)) {
//		  dup.add(items);
//	  }
//  }
//
//  
//System.out.print(dup);
//
//	}
//
//}
//
