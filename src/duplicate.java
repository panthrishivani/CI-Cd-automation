import java.util.HashSet;

public class duplicate {
	public static void main(String[] args){
        int[] arr = {10,30,10,9,8,7,9};
        HashSet<Integer> hs=new HashSet<>();
        for(int newhs:arr){
            if(!hs.add(newhs)){
                System.out.print("n:"+hs);

//                System.out.println("duplicate number in array"+newhs);
//                System.out.print("newhs:"+hs);

            }
        }


}
}


