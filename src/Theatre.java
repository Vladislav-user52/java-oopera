import java.util.ArrayList;

public class Theatre {

    public static void main(String[] args) {

        Actor actor1 = new Actor("Иван", "Петров", Gender.MALE, 180);
        Actor actor2  = new Actor("Александр", "Иванов", Gender.MALE, 170);
        Actor actor3 = new Actor("Ксения", "Петрова", Gender.FEMALE, 165);

        Director director1 = new Director("Наталья", "Алексеева", Gender.FEMALE, 5);
        Director director2 = new Director("Алексей", "Марков", Gender.MALE, 10);

        Person tchaikovsky = new Person("Пётр", "Чайковский", Gender.MALE);
        Person prokofiev = new Person("Сергей", "Прокофьев", Gender.MALE);
        Person petipa = new Person("Мариус", "Петипа", Gender.MALE);

        ArrayList<Actor> showActors = new ArrayList<>();
        showActors.add(actor1);
        showActors.add(actor2);

        Show show = new Show(120, "спектакль", director1, showActors);
        show.printListOfActors();

        ArrayList<Actor> operaActors = new ArrayList<>();
        operaActors.add(actor2);
        operaActors.add(actor3);

        Opera opera = new Opera(180, "Оперный спектакль", director2, operaActors,
                tchaikovsky, "Оперное либретто",40  );

        opera.printListOfActors();

        ArrayList<Actor> balletActors = new ArrayList<>();
        balletActors.add(actor1);
        balletActors.add(actor2);
        balletActors.add(actor3);

        Ballet ballet = new Ballet(150, "Балет", director1, balletActors, prokofiev,
                "Либретто балета",petipa );

        ballet.printListOfActors();

        show.changeActor("Петров", actor3);

        show.printListOfActors();

        System.out.println(ballet);
        System.out.println(opera);

        opera.changeActor("Петров", actor2);
    }



}
