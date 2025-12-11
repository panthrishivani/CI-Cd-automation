import java.util.HashSet;

public class Removeduplicates {

	public static void main(String[] args) {
		int[] arr1 = {10,20,10,40,50,10,50,60,80,40};
		HashSet<Integer> duplicat_remove =new HashSet<>();
		for(int uniquenum :arr1) {
			duplicat_remove.add(uniquenum);
		}
		System.out.print(duplicat_remove);

	}

}
