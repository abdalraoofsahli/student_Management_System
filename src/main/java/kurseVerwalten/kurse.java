package kurseVerwalten;

public class kurse implements KursInterface {
    private int id;
    private String firstName;
    private String lastName;
    private double avrageGrade;
    private int number;

    public kurse(int id, String firstName, String lastName, double avrageGrade, int number) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.avrageGrade = avrageGrade;
        this.number = number;
    }
    public int getId() {
        return id;
    }
    public int getNumber() {
        return number;
    }
    public String getName() {
        return firstName + " " + lastName;
    }
    public double getAverageGrade() {
        return avrageGrade;
    }



}
