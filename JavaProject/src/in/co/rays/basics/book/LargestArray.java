package in.co.rays.basics.book;

public class LargestArray {
	
	static int largestNumber(int[] arr) {
		int n=0;
		for(int i=0;i<=arr.length-1;i++) {
			if(arr[i]>n)
				n=arr[i];
		}
		return n;
	}
	
	public static void main(String[] args) {
		int[] arr= {10,20,30,40,50};
		int n=largestNumber(arr);
		System.out.println("Largest number in array: "+ n);
		
	}

}
