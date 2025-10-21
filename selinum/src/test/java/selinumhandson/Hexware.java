package selinumhandson;

public class Hexware {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String input = "HexAwarE";
        StringBuilder output = new StringBuilder();

        for (char ch : input.toCharArray()) {
            if (Character.isUpperCase(ch)) {
                output.append(Character.toLowerCase(ch));
            } else if (Character.isLowerCase(ch)) {
                output.append(Character.toUpperCase(ch));
            } else {
                output.append(ch); // Keep non-alphabetic characters unchanged
            }
        }
        System.out.println("Original: " + input);
        System.out.println("Converted: " + output.toString());
	}
}
