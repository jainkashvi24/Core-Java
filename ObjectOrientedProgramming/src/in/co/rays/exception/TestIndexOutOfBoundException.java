package in.co.rays.exception;

public class TestIndexOutOfBoundException {
	public static void main(String[] args) {
		int[] arr = { 10, 20, 30, 40, 50 };
		try {
			System.out.println(arr[5]);
		} catch (IndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}
	}

}
