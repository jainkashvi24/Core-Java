package in.co.rays.exception;

public class CustomException extends RuntimeException {

	public CustomException() {
		super("User not found");
	}

}
