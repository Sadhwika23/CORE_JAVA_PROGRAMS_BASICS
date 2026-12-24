package ifelsePrograms;

public class CharacterAnalyzer {
	char character;

	public CharacterAnalyzer(char character) {
		this.character = character;
	}

	boolean isUpperCase() {
		if (character >= 'A' && character <= 'Z') {
			return true;
		}
		return false;
	}

	boolean isLowerCase() {
		if (character >= 'a' && character <= 'z') {
			return true;
		}
		return false;
	}

	boolean isDigit() {
		if (character >= '0' && character <= '9') {
			return true;
		}
		return false;
	}

	void display() {
		System.out.println("character: " + character);
		System.out.println("uppercase: " + isUpperCase());
		System.out.println("LowerCase:" + isLowerCase());
		System.out.println("Digit: " + isDigit());
		System.out.println();
	}

	public static void main(String[] args) {
		CharacterAnalyzer c = new CharacterAnalyzer('a');
		c.display();
		CharacterAnalyzer c1 = new CharacterAnalyzer('A');
		c1.display();
		CharacterAnalyzer c2 = new CharacterAnalyzer('7');
		c2.display();
	}

}
