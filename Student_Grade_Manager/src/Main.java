import java.util.Scanner;

public class Main {
    public static int getNumberOfStudents (
            Scanner inputScanner
    ) {
        int numStudents;
        do {
            System.out.print( "Please enter the number of students: ");
            numStudents = inputScanner.nextInt();

            if ( numStudents <= 0 ) {
                System.out.println( "Invalid number of students entered!!! Number of students must be a positive non-zero number");
            }
            else {
                break;
            }
        } while ( true );

        return numStudents;
    }

    public static int getUniqueId (
            Scanner inputScanner,
            Student[] students,
            int studentIndex
    ) {
        int studentId;
        boolean studentFound;
        do {
            studentFound = false;
            System.out.print( "Please enter a unique ID for student no." + ( studentIndex + 1 ) + ": " );
            studentId = inputScanner.nextInt();

            for ( int index = 0; index < studentIndex; index++ ) {
                if ( students[index].getId() == studentId ) {
                    studentFound = true;
                    break;
                }
            }

            if ( studentFound ) {
                System.out.println( "This ID already exists!! Please try again" );
            }
            else {
                break;
            }
        } while (true);

        return studentId;
    }

    public static double getStudentGrade (
            Scanner inputScanner,
            String subjectName
    ) {
        double gradeEntered;
        do {
            System.out.print( "Please enter the " + subjectName + " grade: " );
            gradeEntered = inputScanner.nextDouble();

            if ( Student.isInvalidGrade(gradeEntered) ) {
                System.out.print( "Invalid grade entered!!! " );
                System.out.println( "Please enter a valid grade from 0 to " + Student.MAX_GRADE );
            }
            else {
                break;
            }
        } while ( true );

        return gradeEntered;
    }

    public static void fillStudentsInformation (
            Scanner inputScanner,
            Student[] students
    ) {
        String name;
        int uniqueId;
        double mathsGrade;
        double scienceGrade;
        for ( int studentIndex = 0; studentIndex < students.length; studentIndex++ ) {
            uniqueId = getUniqueId(inputScanner, students, studentIndex);
            inputScanner.nextLine();

            System.out.print( "Please enter the student name: " );
            name = inputScanner.nextLine();

            mathsGrade = getStudentGrade(inputScanner, "maths");
            scienceGrade = getStudentGrade(inputScanner, "science");

            students[studentIndex] = new Student(uniqueId, name, mathsGrade, scienceGrade);
        }
    }



    public static void displayAllStudents (
            Student[] students
    ) {
        System.out.println( "Number of students currently in the system = " + Student.getStudentCount() + " students");
        for ( int index = 0; index < students.length; index++ ) {
            System.out.println( "Student no." + (index + 1) + " information:" );
            students[index].displayInfo();
        }
    }

    public static Student getStudentById (
            Student[] students,
            int studentId
    ) {
        for ( int index = 0; index < students.length; index++ ) {
            if ( students[index].getId() == studentId ) {
                return students[index];
            }
        }
        return null;
    }
    public static void searchStudentById (
            Scanner inputScanner,
            Student[] students
    ) {
        int enteredStudentId;
        System.out.print("Please enter the ID of the student you are searching for: ");
        enteredStudentId = inputScanner.nextInt();

        Student foundStudent = getStudentById(students, enteredStudentId);
        if ( foundStudent != null ) {
            System.out.println("Student Found!! Here is his/her information:");
            foundStudent.displayInfo();
        }
        else {
            System.out.println( "Sorry! Student ID entered is not found in our system" );
        }
    }

    public static void updateStudentGrades (
            Scanner inputScanner,
            Student[] students
    ) {
        int enteredStudentId;
        System.out.print("Please enter the ID of the student you want to update his/her grades: ");
        enteredStudentId = inputScanner.nextInt();

        Student foundStudent = getStudentById(students, enteredStudentId);

        if ( foundStudent == null ) {
            System.out.println( "Sorry! Student ID entered is not found in our system" );
        }
        else {
            System.out.println("Student Found!! Here is his/her information:");
            foundStudent.displayInfo();

            System.out.println("Please enter the to-be-updated maths grade for the student: ");
            double newMathsGrade = inputScanner.nextDouble();

            System.out.println("Please enter the to-be-updated science grade for the student: ");
            double newScienceGrade = inputScanner.nextDouble();

            foundStudent.setMathGrade(newMathsGrade);
            foundStudent.setScienceGrade(newScienceGrade);

            System.out.println("Maths grade after the update: " + foundStudent.getMathGrade());
            System.out.println("Science grade after the update: " + foundStudent.getScienceGrade());
        }
    }


    public static void displayStudentWithHighestAverage(
            Student[] students
    ) {
        int maxAverageIndex = 0;
        double maxAverage = 0.0;

        for ( int index = 0; index < students.length; index++ ) {
            double currentAverage = students[index].getAverage();
            if ( currentAverage > maxAverage ) {
                maxAverage = currentAverage;
                maxAverageIndex = index;
            }
        }

        System.out.println("Here is the student info with the highest average:");
        students[maxAverageIndex].displayInfo();
    }

    public static void displayPassedStudents(
            Student[] students
    ) {
        System.out.println("Here are the passed students' info:");
        for ( int index = 0; index < students.length; index++ ) {
            if ( students[index].getAverage() >= Student.MIN_PASSED_AVERAGE_GRADE ) {
                students[index].displayInfo();
            }
        }
    }

    public static void displayPassFailStatistics (
            Student[] students
    ) {
        int numPassed = 0;
        int numFailed = 0;

        for ( int index = 0; index < students.length; index++ ) {
            if ( students[index].getAverage() >= Student.MIN_PASSED_AVERAGE_GRADE ) {
                numPassed++;
            }
            else {
                numFailed++;
            }
        }

        System.out.println("Number of passed students: " + numPassed + " students");
        System.out.println("Number of failed students: " + numFailed + " students");
    }

    public static void displayAllStudentsByHighestAverage (
            Student[] students
    ) {
        Student[] sortedStudents = new Student[students.length];
        for ( int index = 0; index < students.length; index++ ) {
            sortedStudents[index] = students[index];
        }
        int maxAverageIndex;
        double maxAverage;
        Student tempStudent;

        for ( int currentIndex = 0; currentIndex < (sortedStudents.length - 1); currentIndex++ ) {
            maxAverageIndex = currentIndex;
            maxAverage = sortedStudents[currentIndex].getAverage();
            for ( int searchIndex = (currentIndex + 1); searchIndex < sortedStudents.length; searchIndex++ ) {
                double currentAverage = sortedStudents[searchIndex].getAverage();
                if ( currentAverage > maxAverage ) {
                    maxAverage = currentAverage;
                    maxAverageIndex = searchIndex;
                }
            }

            tempStudent = sortedStudents[maxAverageIndex];
            sortedStudents[maxAverageIndex] = sortedStudents[currentIndex];
            sortedStudents[currentIndex] = tempStudent;
        }

        System.out.println("Here is the students info sorted by highest average:");
        for ( int index = 0; index < sortedStudents.length; index++ ) {
            sortedStudents[index].displayInfo();
        }
    }

    public static void main (String[] args) {
        System.out.println("Welcome to our student grade manager!!!!");
        Scanner inputScanner = new Scanner(System.in);

        int numStudents = getNumberOfStudents(inputScanner);
        Student[] students = new Student[numStudents];
        fillStudentsInformation(inputScanner, students);

        int userChoice;
        do {
            System.out.println( "====Student Grade Manager Menu====" );
            System.out.println( "1. Display All Students" );
            System.out.println( "2. Search Student By ID" );
            System.out.println( "3. Update Student Grades" );
            System.out.println( "4. Display student with highest average" );
            System.out.println( "5. Display passed students" );
            System.out.println( "6. Display number of passed/failed students" );
            System.out.println( "7. Display All students sorted from highest to lowest average" );
            System.out.println( "0. Exit" );
            System.out.println( "==================================" );

            System.out.print("Please enter your choice: ");
            userChoice = inputScanner.nextInt();
            inputScanner.nextLine();

            if ( userChoice == 0 ) {
                System.out.println( "Thank you for using our program!!!" );
                break;
            }

            switch ( userChoice ) {
                case 1 -> displayAllStudents(students);
                case 2 -> searchStudentById(inputScanner, students);
                case 3 -> updateStudentGrades(inputScanner, students);
                case 4 -> displayStudentWithHighestAverage(students);
                case 5 -> displayPassedStudents(students);
                case 6 -> displayPassFailStatistics(students);
                case 7 -> displayAllStudentsByHighestAverage(students);
                default -> System.out.println("Invalid choice entered!! Please try again");
            }
        } while ( true );
        inputScanner.close();
    }
}
