package in.co.rays.threadClass;

public class TestHelloThread {
	public static void main(String[] args) {
		HelloThread t1 = new HelloThread("Kashvi");
		HelloThread t2 = new HelloThread("Saloni");

		t1.start();
		t2.start();

	}

}
