package in.co.rays.basics;

public class Anagram {
	public static void main(String[] args) {
		String str1 = "silent";
		String str2 = "listen";

		if (str1.length() != str2.length()) {
			System.out.println("Not an Anagram");
		}

		char[] charArr1 = new char[str1.length()];
		char[] charArr2 = new char[str2.length()];

		for (int i = 0; i < str1.length(); i++) {
			charArr1[i] = str1.charAt(i);
			charArr2[i] = str2.charAt(i);
		}

		for (int i = 0; i < charArr1.length; i++) {

			for (int j = i + 1; j < charArr1.length; j++) {

				if (charArr1[i] < charArr1[j]) {
					char temp = charArr1[i];
					charArr1[i] = charArr1[j];
					charArr1[j] = temp;
				}

				if (charArr2[i] < charArr2[j]) {
					char temp = charArr2[i];
					charArr2[i] = charArr2[j];
					charArr2[j] = temp;
				}
			}
		}

		boolean isAnagram = true;
		for (int i = 0; i < charArr2.length; i++)
			if (charArr1[i] != charArr2[i]) {
				isAnagram = false;
				break;
			}

		if (isAnagram)
			System.out.println("String is an Anagram");
		else
			System.out.println("String is not anagram");

	}
}
