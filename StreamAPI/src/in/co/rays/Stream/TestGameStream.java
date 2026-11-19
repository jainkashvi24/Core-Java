package in.co.rays.Stream;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class TestGameStream {
	public static void main(String[] args) {
		List<Contestant> list = new ArrayList<>();
		list.add(new Contestant("Kashvi", "9407390270"));
		list.add(new Contestant("Saloni", "8109021055"));
		list.add(new Contestant("Kriti", "9824390276"));
		list.add(new Contestant("Kriti", "9824390276"));
		list.add(new Contestant("Harshita", "9856390276"));
		list.add(new Contestant("Ayushi", "9824390276"));
		list.add(new Contestant("Aarti", "9824309276"));
		list.add(new Contestant("Sapna", "9829890276"));
		list.add(new Contestant("Advik", "9786590276"));
		list.add(new Contestant("Anjali", "982445027"));

		list.stream().map(e -> e.mob).forEach(System.out::println);
		System.out.println("----------");
		list.stream().map(e -> e.mob).filter(e -> e.length() == 10).forEach(System.out::println);
		System.out.println("----------");
		list.stream().map(e -> e.mob).filter(e -> e.length() == 10).distinct().forEach(System.out::println);
		System.out.println("----------");
		list.stream().map(e -> e.mob).filter(e -> e.length() == 10).distinct()
				.collect(Collectors.collectingAndThen(Collectors.toList(), e -> {
					Collections.shuffle(e);
					return e.stream();
				})).forEach(System.out::println);
	}

}
