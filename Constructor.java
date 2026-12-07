public class Constructor {
	public static void main(String[] args) {
		
		Student student = new Student("Miike H");

		System.out.println(student.name);

	}
}


class Student {
	String name;

	Student(String name) {
		this.name = name;
	}
}