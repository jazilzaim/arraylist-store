import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(5, "Alice", "Seattle"));
        students.add(new Student(2, "John", "Lynnwood"));
        students.add(new Student(9, "Maria", "Everett"));
        students.add(new Student(1, "Zack", "Bothell"));
        students.add(new Student(7, "Brian", "Redmond"));
        students.add(new Student(3, "Olivia", "Tacoma"));
        students.add(new Student(10, "Chris", "Bellevue"));
        students.add(new Student(4, "Sophia", "Kent"));
        students.add(new Student(6, "David", "Renton"));
        students.add(new Student(8, "Emma", "Shoreline"));

        System.out.println("Original List:");
        students.forEach(System.out::println);

        // Sort by name
        System.out.println("\nSorted by Name:");
        SelectionSort.selectionSort(students, new SortByName());
        students.forEach(System.out::println);

        // Sort by roll number
        System.out.println("\nSorted by Roll Number:");
        SelectionSort.selectionSort(students, new SortByRollNumb());
        students.forEach(System.out::println);
    }
}
