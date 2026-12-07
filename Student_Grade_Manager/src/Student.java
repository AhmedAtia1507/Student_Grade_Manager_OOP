public class Student {
    public static final double MAX_GRADES = 100.0;

    private static int studentCount;

    private final int id;
    private String name;
    private double mathGrade;
    private double scienceGrade;

    static {
        studentCount = 0;
    }

    public Student ( int id, String name, double mathGrade, double scienceGrade ) {
        this.id = id;
        studentCount++;
    }
    public Student ( int id, String name ) {
        this(id, name, 0.0, 0.0);
    }
}
