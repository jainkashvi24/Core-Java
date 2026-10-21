package in.co.rays.encapsulation;

public class FoodOrder {

	private int orderId;
	private String customerName;
	private String foodItem;
	private int quantity;
	private double totalAmount;

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public void setFoodItem(String foodItem) {
		this.foodItem = foodItem;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public int getOrderId() {
		return orderId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public String getFoodItem() {
		return foodItem;
	}

	public int getQuantity() {
		return quantity;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

}
