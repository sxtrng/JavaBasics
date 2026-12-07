public class String_A {
	public static void main(String[] args) {
		
		String s1 = "This is a string.";
		System.out.println(s1);

		s1 = "Strings can be reassigned";
		System.out.println(s1);


		s1 = "Java";
		int stringLength = s1.length();

		System.out.printf("%s is %d characters long.\n", s1, stringLength);

	}
}