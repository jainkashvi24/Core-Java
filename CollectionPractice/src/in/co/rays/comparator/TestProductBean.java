package in.co.rays.comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestProductBean {
	public static void main(String[] args) {
		ProductBean bean1 = new ProductBean(1, "electronic", "Mi");
		ProductBean bean2 = new ProductBean(3, "Automobiles", "BMW");
		ProductBean bean3 = new ProductBean(5, "electronic", "Realme");
		ProductBean bean4 = new ProductBean(2, "cosmetics", "Powder");
		ProductBean bean5 = new ProductBean(4, "cosmetics", "Cream");
		

		List<ProductBean> list = new ArrayList<>();
		list.add(bean1);
		list.add(bean2);
		list.add(bean3);
		list.add(bean4);
		list.add(bean5);
		for (ProductBean b : list)
			System.out.println(b);
		SortByProductId byId = new SortByProductId();
		Collections.sort(list, byId);
		for (ProductBean b : list)
			System.out.println(b);
		
	}

}
