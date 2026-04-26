import java.util.Comparator;

public class SortByRollNumb implements Comparator<Student> {
    @Override
    public int compare(Student a, Student b) {
        return a.rollnumb - b.rollnumb;
    }
}
