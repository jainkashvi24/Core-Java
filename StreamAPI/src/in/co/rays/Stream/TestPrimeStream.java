package in.co.rays.Stream;

import java.util.ArrayList;
import java.util.List;

public class TestPrimeStream {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();

		for (int i = 1; i <= 10; i++) {
			list.add(i);
		}
		list.forEach(System.out::println);

		System.out.println("-------");
		list.stream().filter(n -> {
			if (n <= 1)
				return false;

			for (int i = 2; i < n; i++) {
				if (n % i == 0) {
					return false;
				}
			}
			return true;
		}).forEach(System.out::println);
	}
}
