
public class SecondMax {

	public static void main(String[] args) {
      int arr[]= {10,20,30,40,50,100,58,69};
      int setmax=0;
      for(int i=0;i<=arr.length;i++) {
    	if(arr[i]<setmax)  {
    		System.out.print("l" +arr[i]);
    	}
      
    	else {
    		System.out.print("largest" +setmax);
   
    	}
	}

	}
}
