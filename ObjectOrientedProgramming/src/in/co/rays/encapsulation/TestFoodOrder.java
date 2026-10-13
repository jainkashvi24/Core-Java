package in.co.rays.encapsulation;

public class TestFoodOrder {
	
	public static void main(String[] args) {
		FoodOrder fd= new FoodOrder();
		fd.setOrderId(1);
		fd.setCustomerName("Kashvi");
		fd.setFoodItem("Baked Veg");
		fd.setTotalAmount(400);
		
		System.out.println(fd.getOrderId());
		System.out.println(fd.getCustomerName());
		System.out.println(fd.getFoodItem());
		System.out.println(fd.getTotalAmount());
	}

}
