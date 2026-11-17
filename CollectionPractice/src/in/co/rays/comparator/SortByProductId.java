package in.co.rays.comparator;

import java.util.Comparator;

public class SortByProductId implements Comparator<ProductBean> {
	
	@Override
	public int compare(ProductBean o1, ProductBean o2) {
		
		return o1.id-o2.id;
	}
	

}
