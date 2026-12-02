import java.util.ArrayList;

public class Theatre {
    public static void main(String[] args) {
        ArrayList<Actor> listOfActors = new ArrayList<>();
        listOfActors.add(new Actor("Иван", "Петров", Gender.MALE, 180));
        listOfActors.add(new Actor("Александр", "Иванов", Gender.MALE, 170));
        listOfActors.add(new Actor("Ксения", "Петрова", Gender.FEMALE, 165));

        Director director1 = new Director("Наталья", "Алексеева", Gender.FEMALE, 5);
        Director director2 = new Director("Алексей", "Марков", Gender.MALE, 10);

        Show show = new Show();
    }



}
