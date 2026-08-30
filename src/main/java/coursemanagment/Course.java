package coursemanagment;

public class Course implements CourseInterface {
    private int id;
    private String name;
    private int number;

    public Course(int id, String name, int number) {
        this.id = id;
        this.name=name;
        this.number = number;
    }
    public int getId() {
        return id;
    }
    public int getNumber() {
        return number;
    }
    public String getName() {
        return name;
    }
}
