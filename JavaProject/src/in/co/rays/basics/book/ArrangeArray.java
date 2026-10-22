package in.co.rays.basics.book;

public class ArrangeArray {

	public static void main(String[] args) {
		int[] a = { 20, 2, 40, 50, 5, 22 };

		for (int i = 0; i < a.length; i++) {
			for (int j = i; j <= a.length - 1; j++) {
				if (a[i] > a[j]) {
					int temp = a[i];
					a[i] = a[j];
					a[j] = temp;
				}
			}
		}
		for (int k = 0; k < a.length; k++)
			System.out.println(a[k]);
	}

}
