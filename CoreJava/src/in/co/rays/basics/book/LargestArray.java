package in.co.rays.basics.book;

public class LargestArray {

	static int largestNumber(int[] arr) {
		int n = arr[0];
		for (int i = 1; i <= arr.length - 1; i++) {
			if (arr[i] > n)
				n = arr[i];
		}
		return n;
	}

	public static void main(String[] args) {
		int[] arr = { 2, 20, 50, 30, 24, 60 };
		int n = largestNumber(arr);
		System.out.println("Largest number in array: " + n);

	}

}
