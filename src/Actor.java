public class Actor extends Person {

    private double height;

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    @Override
    public String toString() {
        return getName() + " " + getSurname() + " (" + getHeight() + ")";
    }

    public Actor (String name, String surname, Gender gender, double height) {
        super(name, surname, gender);
        this.height = height;
    }
}
