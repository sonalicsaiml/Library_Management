package library.users;

public class Librarian extends User {
    private String accessLevel;

    public Librarian(String name, int userId, String accessLevel) {
        super(name, userId);
        this.accessLevel = accessLevel;
    }

    public String getAccessLevel() {
        return accessLevel;
    }
}