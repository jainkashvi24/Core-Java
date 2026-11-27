package in.co.rays.threadClass;

public class TestHelloRunnable {

	public static void main(String[] args) {
		HelloRunnable t1 = new HelloRunnable("Anjali");
		HelloRunnable t2 = new HelloRunnable("Kashvi");

		Thread h1 = new Thread(t1);
		Thread h2 = new Thread(t2);

		h1.start();
		h2.start();
	}

}
