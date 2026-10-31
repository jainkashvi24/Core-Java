package in.co.rays.p01basics;

public class TestStaticBlock {
   static {
	   System.out.println("first call");
   }
   
   public static void main(String[] args) {
	System.out.println("second call");
}
}
