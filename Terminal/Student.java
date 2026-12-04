
public class Student extends Person {

    private int studentId;
    private String department;
    private String mobileNumber;

    // Constructor with default department and mobile
    public Student(int studentId, String studentName) {

        this(
            studentId,
            studentName,
            "Not specified",
            ""
        );
    }

    // Constructor with all student information
    public Student(
            int studentId,
            String studentName,
            String department,
            String mobileNumber) {

        super(studentName);

        this.studentId = studentId;
        this.department = department;
        this.mobileNumber = mobileNumber;
    }

    // Getter methods
    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return getName();
    }

    public String getDepartment() {
        return department;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    // Setter methods
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void setStudentName(String studentName) {
        setName(studentName);
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    // Validate Bangladesh mobile number
    public static boolean isValidMobileNumber(
            String mobileNumber) {

        return mobileNumber != null
                && mobileNumber.matches("^01[3-9][0-9]{8}$");
    }

    // Display student information
    @Override
    public void displayInfo() {

        System.out.println("\n--- Student Information ---");

        System.out.println(
            "Student ID: " + studentId
        );

        System.out.println(
            "Student Name: " + getName()
        );

        System.out.println(
            "Department: " + department
        );

        System.out.println(
            "Mobile Number: " + mobileNumber
        );
    }
}
