package src.src;

public class Scientist {
    private int id;
    private String name;
    private String field;
    private String email;

    public Scientist(int id, String name, String field, String email) {
        this.id = id;
        this.name = name;
        this.field = field;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getField() {
        return field;
    }

    public String getEmail() {
        return email;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setField(String field) {
        this.field = field;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}