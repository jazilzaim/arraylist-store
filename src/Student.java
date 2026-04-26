public class Student {
    int rollnumb;
    String name;
    String address;

    public Student(int rollnumb, String name, String address) {
        this.rollnumb = rollnumb;
        this.name = name;
        this.address = address;
    }

    @Override
    public String toString() {
        return rollnumb + " | " + name + " | " + address;
    }
}
