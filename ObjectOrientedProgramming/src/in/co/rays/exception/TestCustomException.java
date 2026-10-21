package in.co.rays.exception;

public class TestCustomException {

	public static void main(String[] args) {
		String login = "admin123";
		if (login == "admin")
			System.out.println("User found");
		else
			throw new CustomException();
	}

}
