class CopyConstructor {
	public static void main(String[] args) {

		Thing t1 = new Thing("Strings", 123);
		Thing t2 = new Thing(t1);

		t1.displayClass();
		t2.displayClass();
		
	}
}

class Thing {
	String string;
	int integer; 

	Thing(String string, int integer) {
		this.string = string;
		this.integer = integer;
	}

	Thing(Thing t) {
		this.string = t.string;
		this.integer = t.integer;
	}

	void displayClass() {
		System.out.println(string);
		System.out.println(integer);
	}
}