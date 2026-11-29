package model;

/** Parent class for application users (Inheritance + Abstraction). */
public abstract class User {
    protected int userId;
    protected String userName;

    public User(int userId, String userName) {
        this.userId = userId;
        this.userName = userName;
    }

    public abstract void displayRole();

    /** Role based behaviour: only Admin can delete records. */
    public boolean canDelete() {
        return false;
    }

    public int getUserId() { return userId; }
    public String getUserName() { return userName; }
}
