package in.co.rays.Iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TestIterator {

	public static void main(String[] args) {
		List<String> list = new ArrayList<>();
		list.add("apple");
		list.add("banana");
		list.add("mango");
		list.add("guvava");
		list.add("Dragon Fruit");
		list.add("Kiwi");
		list.add("langoon");
		list.add("litchi");

		Iterator<String> it = list.iterator();
		// fail-fast condition- after creating of Iterator object we cannot add
		// elements
		while (it.hasNext()) {
			Object o = it.next();
			System.out.println(o);

			if (o.equals("Kiwi")) {
				it.remove();
			}

		}

		System.out.println(list);
	}
}