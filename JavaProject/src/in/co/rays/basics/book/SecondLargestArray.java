package in.co.rays.basics.book;

public class SecondLargestArray {
		
		static int secondLargestNumber(int[] arr) {
			int f=arr[0],s=arr[0];
			for(int i=1;i<=arr.length-1;i++) {
				if(arr[i]>f)
					f=arr[i];
				
			}
			return s;
		}
		
		public static void main(String[] args) {
			int[] arr= {10,20,30,40,50};
			int n=secondLargestNumber(arr);
			System.out.println("Largest number in array: "+ n);
			
		}

	}



