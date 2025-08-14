package library.users;


public class Student extends User {
    private String major;

    public Student(String name, int userId, String major) {
        super(name, userId);
        this.major = major;
    }

    public String getMajor() {
        return major;
    }
}