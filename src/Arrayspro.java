
public class Arrayspro {

	public static void main(String[] args) {
		int[] arr= {10,20,30,100,40,50,60,-1};
		
		
		
//		for(int i=arr.length-1;i>=0;i--) {
//			System.out.println(arr[i]);
//		}

		int max=arr[0];
		int min=arr[0];

		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
			if(arr[i]<min) {
				min=arr[i];
			}
		}
		
		System.out.println(max);
		System.out.println(min);

		
	}
	

}
