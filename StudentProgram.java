public class StudentProgram {
    public static void main(String[] args) {

        Student student = new Student(666, "name");

        student.display();

    }
}

class Student {
    int id;
    String name;

    Student(){}
    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.printf("Name: %s\nID: %d\n", name, id);
    }
}
