package friendList;

public class Friend {

    private String firstname, lastname;

    public Friend() {
    }

    public Friend(String firstname, String lastname) {
        this.firstname = firstname;
        this.lastname = lastname;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    @Override
    public String toString() {
        return "Friend [firstname=" + firstname + ", lastname=" + lastname + "]";
    }

}
