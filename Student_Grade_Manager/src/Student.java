import java.awt.desktop.SystemEventListener;

public class Student {
    // Maximum allowed grade for any subject
    public static final double MAX_GRADE = 100.0;
    public static final double MIN_PASSED_AVERAGE_GRADE = 60.0;

    // Tracks the total number of created Student objects
    private static int studentCount;

    // Student attributes
    private final int id;
    private String name;
    private double mathGrade;
    private double scienceGrade;

    // Initializes the student counter
    static {
        studentCount = 0;
    }

    // Constructor of a student object with all attributes
    public Student ( int id, String name, double mathGrade, double scienceGrade ) {
        this.id = id;
        this.name = name;
        setMathGrade(mathGrade);
        setScienceGrade(scienceGrade);
        studentCount++;
    }
    // Constructor of a student object with default grades (zero)
    public Student ( int id, String name ) {
        this(id, name, 0.0, 0.0);
    }

    // Checks whether a grade is outside the allowed range
    public static boolean isInvalidGrade ( double grade ) {
        return ( ( grade < 0 ) || ( grade > MAX_GRADE ) );
    }

    // Returns the total number of created students
    public static int getStudentCount() {
        return studentCount;
    }

    // Returns the student's ID
    public int getId() {
        return this.id;
    }

    // Returns the student's name
    public String getName() {
        return this.name;
    }

    // Sets the student's name if it is not null nor blank
    public void setName(String name) {
        if ( name == null || name.trim().isEmpty() ) {
            System.out.println( "Invalid name entered!!!" );
            System.out.println( "Name must not be blank string or null" );
        }
        else {
            this.name = name;
        }
    }

    // Returns the student's maths grade
    public double getMathGrade() {
        return this.mathGrade;
    }

    // sets the maths grade if it is within the allowed range
    public void setMathGrade(double mathGrade) {
        if ( isInvalidGrade(mathGrade) ) {
            System.out.println( "Invalid Math Grade Entered!!!" );
            System.out.println( "Grade must be a positive or zero value that does not exceed " + MAX_GRADE);
            return;
        }
        this.mathGrade = mathGrade;
    }

    // Returns the science grade
    public double getScienceGrade() {
        return this.scienceGrade;
    }

    // sets the science grade if it is within the allowed range
    public void setScienceGrade(double scienceGrade) {
        if ( isInvalidGrade(scienceGrade) ) {
            System.out.println( "Invalid Science Grade Entered!!!" );
            System.out.println( "Grade must be a positive or zero value that does not exceed " + MAX_GRADE);
            return;
        }
        this.scienceGrade = scienceGrade;
    }

    // Returns the average of the maths and science grades
    public double getAverage() {
        return ( ( this.mathGrade + this.scienceGrade ) / 2.0 );
    }

    // "Pass" ---> Average grade >= 60
    // "Fail" ---> Otherwise
    public String getStatus() {
        return ( ( this.getAverage() >= MIN_PASSED_AVERAGE_GRADE ) ? "Pass" : "Fail" );
    }

    // Displays the student full information
    public void displayInfo() {
        System.out.println( "====Student Information====");
        System.out.println( "Name: " + this.name );
        System.out.println( "ID: " + this.id );
        System.out.println( "Math Grade: " + this.mathGrade );
        System.out.println( "Science Grade: " + this.scienceGrade );
        System.out.println( "Average Grade: " + this.getAverage() );
        System.out.println( "Student Status: " + this.getStatus() );
        System.out.println( "==========================" );
    }
}
