package in.co.rays.string;

public class TestMethods {
	
	public static void main(String[] args) {
		
		String s1 = "Hello Kashvi";
		String s2 ="Welcome to World of Java";
		
		// length()
		System.out.println("Length of s1: " + s1.length());
		
		// charAt()
		System.out.println("Character at index 1 of s1: " + s1.charAt(1));
		
		// concat()
		System.out.println("Concatenation of s1 and s2: " + s1.concat(s2));
		
		// equals()
		System.out.println("s1 equals s2: " + s1.equals(s2));
		
		// equalsIgnoreCase()
		System.out.println("s1 equalsIgnoreCase 'hello': " + s1.equalsIgnoreCase("hello"));
		
		// toUpperCase()
		System.out.println("s1 in uppercase: " + s1.toUpperCase());
		
		// toLowerCase()
		System.out.println("s2 in lowercase: " + s2.toLowerCase());
		
		// substring()
		System.out.println("Substring of s1 from index 1 to 3: " + s1.substring(1, 3));
		
		// indexOf()
		System.out.println("Index of 'l' in s1: " + s1.indexOf('l'));
		
		// indexOf()
				System.out.println("Index of 'l' in s1: " + s1.indexOf("kashvi"));
				
	}

}
