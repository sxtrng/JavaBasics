public class ClassOne {
	public static void main(String[] args) {
		
		Thing thingOne = new Thing(1, "one", 'c');

		thingOne.printInformation();

	}
}


class Thing {

	int number;
	String word;
	char letter;

	Thing(int number, String word, char letter) {
		this.number = number;
		this.word = word;
		this.letter = letter;
	}

	void printInformation() {
		System.out.printf("%d\n%s\n%c\n", number, word, letter);
	}

}